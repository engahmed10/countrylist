package com.walmart.countrylist.ui
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.walmart.countrylist.domain.usecase.CountriesUseCase
import com.walmart.countrylist.domain.util.Result
import com.walmart.countrylist.ui.MockData.mockData
import io.mockk.coEvery
import io.mockk.impl.annotations.MockK
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
class CountryViewModelTest {
    @get:Rule
    val instanceExecutorRule = InstantTaskExecutorRule()
    @MockK
    lateinit var useCase: CountriesUseCase
    lateinit var viewModel: CountryViewModel
    private lateinit var testDispatcher: TestDispatcher

    @OptIn(ExperimentalCoroutinesApi::class)
    @Before
    fun setUp() {
        testDispatcher = StandardTestDispatcher()
        Dispatchers.setMain(testDispatcher)
        useCase = mockk()
        viewModel = CountryViewModel(useCase)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `getLiveData() emits Loading and Success state`() = runTest(testDispatcher) {
       coEvery { useCase.invoke() } returns flowOf(
            Result.Loading,
            Result.Success(mockData)
        )
        viewModel.getCountries()
       advanceUntilIdle()

        // Assert
        val result = viewModel.liveData.value
        assertTrue(result is Result.Success)
        assertEquals(mockData, (result as Result.Success).data)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `getLiveData() emits Error state`() = runTest(testDispatcher) {
        val errorMessage = "Network error"
        coEvery { useCase.invoke() } returns flowOf(
            Result.Loading,
            Result.Error(errorMessage)
        )

        viewModel.getCountries()
        advanceUntilIdle()

        val result = viewModel.liveData.value
        assertTrue(result is Result.Error)
        assertEquals(errorMessage, (result as Result.Error).message)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }
}