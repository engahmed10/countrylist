package com.walmart.countrylist.domain.usecase

import com.walmart.countrylist.domain.model.CountryUiModel
import com.walmart.countrylist.domain.util.Result
import kotlinx.coroutines.flow.Flow

interface CountriesUseCase {
    operator fun invoke(): Flow<Result<List<CountryUiModel>>>
}
