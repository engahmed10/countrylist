package com.walmart.countrylist.data.repository

import com.walmart.countrylist.data.mapper.CountryMapper
import com.walmart.countrylist.data.remote.ApiService
import com.walmart.countrylist.domain.model.CountryUiModel
import com.walmart.countrylist.domain.repository.CountryRepository
import retrofit2.Response

class CountryRepositoryImpl(private val apiService: ApiService) : CountryRepository {

    /**
     * we create getCountries method to get List<CountryUiModel> Response from ApiService.
     * /**
     *      * @param Empty.
     *      * @return The corresponding [Response<List<CountryUiModel>>].
     *      */
     **/
    override suspend fun getCountries(): Response<List<CountryUiModel>>? {
        val result = apiService.getCountries()
        return if (result.isSuccessful) {
            result.body()?.let {
                Response.success(CountryMapper.mapToDomainList(it))
            }
        } else {
            result.errorBody()?.let {
                Response.error(400, it)
            }
        }
    }
}