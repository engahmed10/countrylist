package com.walmart.countrylist.ui
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.walmart.countrylist.data.model.CountryListDto
import com.walmart.countrylist.data.remote.ApiService
import com.walmart.countrylist.data.repository.CountryRepositoryImpl
import com.walmart.countrylist.domain.model.CountryUiModel
import com.walmart.countrylist.domain.repository.CountryRepository
import com.walmart.countrylist.domain.usecase.GetCountriesUseCaseImpl
import com.walmart.countrylist.domain.util.Result
import com.walmart.countrylist.ui.MockData.mockApiData
import com.walmart.countrylist.ui.MockData.mockData
import io.mockk.coEvery
import io.mockk.impl.annotations.MockK
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.After
import org.junit.Before

import org.junit.Rule
import org.junit.Test
import retrofit2.Response

class CountryUseCaseTest {

    @get:Rule
    val instanceExecutorRule = InstantTaskExecutorRule()
    @MockK
    lateinit var apiService: ApiService
    lateinit var repository: CountryRepository
    lateinit var countryUseCase: GetCountriesUseCaseImpl
    lateinit var testDispatcher: TestDispatcher

    @OptIn(ExperimentalCoroutinesApi::class)
    @Before
    fun setUp() {
        testDispatcher = StandardTestDispatcher()
        Dispatchers.setMain(testDispatcher)
        apiService = mockk()
        repository = CountryRepositoryImpl(apiService)
        countryUseCase = GetCountriesUseCaseImpl(repository)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `getUseCaseData Loading or Success`() = runTest(testDispatcher) {
        // Arrange
        val mockResponse = Response.success(mockApiData())
        coEvery { apiService.getCountries() } returns mockResponse
        val emissions = mutableListOf<Result<List<CountryUiModel>>>()
        // Launch a coroutine to collect the flow
        val job = launch {
            countryUseCase.invoke().collect { result ->
                emissions.add(result)
            }
        }
        //  time to make sure all emissions are collected
        advanceUntilIdle()
        job.cancel()
        assertEquals(2, emissions.size) // Expect Loading + Success
        assertTrue(emissions[0] is Result.Loading)
        assertTrue(emissions[1] is Result.Success)
        assertEquals(mockData, (emissions[1] as Result.Success).data)

    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `geUseCase loading or Error`() = runTest(testDispatcher) {
        val mockResponse = Response.error<CountryListDto>(
            404,
            "{\"error\":\"Not found\"}"
                .toResponseBody(null)
        )
        coEvery { apiService.getCountries() } returns mockResponse
        val emission = mutableListOf<Result<List<CountryUiModel>>>()
        val job = launch {
            countryUseCase.invoke().collect {
                emission.add(it)
            }
        }
        advanceUntilIdle()
        job.cancel()
        assertEquals(2, emission.size)// loading and error
        assertTrue(emission[0] is Result.Loading)
        assertTrue(emission[1] is Result.Error)
    }
}