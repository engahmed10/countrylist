package com.walmart.countrylist.domain.repository
import com.walmart.countrylist.domain.model.CountryUiModel
import retrofit2.Response
interface CountryRepository {
    suspend fun getCountries(): Response<List<CountryUiModel>>?
}