package com.walmart.countrylist.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.walmart.countrylist.domain.util.Result
import kotlinx.coroutines.launch
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.walmart.countrylist.domain.model.CountryUiModel
import com.walmart.countrylist.domain.usecase.CountriesUseCase
class CountryViewModel(private val getCountriesUseCase: CountriesUseCase) : ViewModel() {
    companion object {
        val myUseCaseKey = object : CreationExtras.Key<CountriesUseCase> {}
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val myUseCase = this[myUseCaseKey] as CountriesUseCase
                CountryViewModel(myUseCase)
            }
        }
    }
    private var _liveData = MutableLiveData<Result<List<CountryUiModel>>>()
    val liveData: LiveData<Result<List<CountryUiModel>>> = _liveData
    /**
     * getCountries method to collect  Flow<Result<List<CountryUiModel>>> data.
     * /**
     *      * @param Empty.
     *      * @return The corresponding [Result<List<CountryUiModel>>].
     *      */
     **/
    fun getCountries() {
        viewModelScope.launch {
            getCountriesUseCase.invoke().collect {
                _liveData.value = it
            }
        }
    }
}