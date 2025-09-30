package com.walmart.countrylist

import Com.walmart.countrylist.R
import Com.walmart.countrylist.databinding.ActivityMainBinding
import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.viewmodel.MutableCreationExtras
import androidx.recyclerview.widget.LinearLayoutManager
import com.walmart.countrylist.data.remote.RetrofitHelper
import com.walmart.countrylist.data.repository.CountryRepositoryImpl
import com.walmart.countrylist.domain.usecase.GetCountriesUseCaseImpl
import com.walmart.countrylist.domain.util.Result
import com.walmart.countrylist.ui.CountryListAdapter
import com.walmart.countrylist.ui.CountryViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val viewModel: CountryViewModel = viewModelInstance()
        val progressBar: ProgressBar = binding.progressBar

        viewModel.getCountries()
        observer(viewModel, progressBar)
    }

    /**
     * observer method to viewmodel data in UI.
     * /**
     *      * @param [CountryViewModel,progressBar] .
     *      * @return Empty.
     *      */
     **/
    @SuppressLint("NotifyDataSetChanged")
    private fun observer(
        viewModel: CountryViewModel,
        progressBar: ProgressBar
    ) {
        viewModel.liveData.observe(this) { countries ->
            when (countries) {
                is Result.Error -> {
                    Log.d("Countries", "Error Loading Data")
                }
                Result.Idle -> {
                    Log.d("Countries", "Not started yet")
                }
                Result.Loading -> {
                    progressBar.visibility = ProgressBar.VISIBLE
                }
                is Result.Success -> {
                    progressBar.visibility = ProgressBar.GONE
                    countries.data.let {
                        val adapter = CountryListAdapter(it)
                        val recycleView = binding.recycleView
                        recycleView.layoutManager = LinearLayoutManager(this)
                        binding.recycleView.adapter = adapter
                        adapter.notifyDataSetChanged()
                    }
                }
            }
        }
    }
    /**
     * create viewModelInstance by using [viewmodel owner, factory].
     * /**
     *      * @param empty .
     *      * @return [CountryViewModel] object.
     *      */
     **/
    private fun viewModelInstance(): CountryViewModel {
        val viewModeStoreOwner: ViewModelStoreOwner = this
        val viewModel: CountryViewModel = ViewModelProvider.create(
            viewModeStoreOwner,
            factory = CountryViewModel.Factory,
            extras = MutableCreationExtras().apply {
                set(
                    CountryViewModel.myUseCaseKey, GetCountriesUseCaseImpl(
                        CountryRepositoryImpl(
                            RetrofitHelper.createRetrofitService()
                        )
                    )
                )
            }
        )[CountryViewModel::class]
        return viewModel
    }
    /**
     * we call  onSaveInstanceState to store small amount of data
     * handel configuration changes in the future.
     * /**
     *      * @param outState .
     *      * @return empty.
     *      */
     **/
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
    }
    /**
     * we call onRestoreInstanceState to get data from bundle
     * wen configuration changed in the future.
     * /**
     *      * @param [savedInstanceState].
     *      * @return empty.
     *      */
     **/
    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
    }
}