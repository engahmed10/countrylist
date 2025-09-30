package com.walmart.countrylist.domain.model

import com.walmart.countrylist.data.model.Currency
import com.walmart.countrylist.data.model.Language

data class CountryUiModel(
    val capital: String?,
    val code: String?,
    val currency: Currency?,
    val flag: String?,
    val language: Language?,
    val name: String?,
    val region: String?
)