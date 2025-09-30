package com.walmart.countrylist.ui
import com.walmart.countrylist.data.model.CountryListDto
import com.walmart.countrylist.data.model.CountryListDtoItem
import com.walmart.countrylist.data.model.Currency
import com.walmart.countrylist.data.model.Language
import com.walmart.countrylist.domain.model.CountryUiModel
object MockData {
    val mockData =
        listOf(
            CountryUiModel(
                "Algiers",
                "DZ",
                Currency(
                    "DZD",
                    "Algerian dinar"
                    ,"د.ج"
                ),
                "https://restcountries.eu/data/dza.svg",
                Language(
                    "ar",
                    "Arabic"
                ),
                "Algeria",
                "AF"
            ),
            CountryUiModel(
                "Baku",
                "AZ",
                Currency(
                    "AZN",
                    "Azerbaijani manat"
                    ,"null"
                ),
                "",
                Language(
                    "az",
                    "Azerbaijani"
                ),
                "Azerbaijani",
                "AS"
            )
        )

    fun mockApiData() : CountryListDto
    {
        val country = CountryListDto(
        )
            country.add(
                CountryListDtoItem(
                    "Algiers",
                    "DZ",
                    Currency(
                        "DZD",
                        "Algerian dinar", "د.ج"
                    ),
                    "https://restcountries.eu/data/dza.svg",
                    Language(
                        "ar",
                        "Arabic"
                    ),
                    "Algeria",
                    "AF"
                )
            )

        country.add(CountryListDtoItem(
            "Baku",
            "AZ",
            Currency(
                "AZN",
                "Azerbaijani manat", "null"
            ),
            "",
            Language(
                "az",
                "Azerbaijani"
            ),
            "Azerbaijani",
            "AS"
        ))
       return country
    }
}