package com.walmart.countrylist.data.remote

import com.walmart.countrylist.data.model.CountryListDto
import retrofit2.Response
import retrofit2.http.GET


interface ApiService {
    /**
     * Api service that includes Retrofit getter method to get  api data.
     **/
    @GET("32dcb892b06648910ddd40406e37fdab/raw")
    suspend fun getCountries(): Response<CountryListDto>
}