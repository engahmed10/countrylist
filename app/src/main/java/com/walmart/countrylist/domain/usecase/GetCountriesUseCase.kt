package com.walmart.countrylist.domain.usecase

import com.walmart.countrylist.domain.repository.CountryRepository
import com.walmart.countrylist.domain.util.Result
import kotlinx.coroutines.flow.flow

class GetCountriesUseCaseImpl(val countryRepository: CountryRepository) : CountriesUseCase {
    /**
     * we create invoke() method to get data from repository.
     * /**
     *      * @param Empty.
     *      * @return The corresponding [FlowCollector<Result<List<CountryUiModel>>].
     *      */
     **/
    override operator fun invoke() = flow {
        emit(Result.Loading)
        val result = countryRepository.getCountries()
        if (result?.isSuccessful == true) {
            result.body()?.let {
                emit(Result.Success(it))
            } ?: emit(Result.Error("No Data found in response"))
        } else {
            result?.message()?.let {
                emit(Result.Error(it))
            }
        }
    }
}