package com.walmart.countrylist.ui

import Com.walmart.countrylist.databinding.RowCountryViewBinding
import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.walmart.countrylist.domain.model.CountryUiModel

class CountryListAdapter(private val countries: List<CountryUiModel>) :
    RecyclerView.Adapter<CountryListAdapter.CountryViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CountryViewHolder {
        val binding =
            RowCountryViewBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CountryViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: CountryViewHolder,
        position: Int
    ) {
        holder.bind(countries[position])
    }

    override fun getItemCount(): Int {
        return countries.size
    }

    class CountryViewHolder(val binding: RowCountryViewBinding) :
        RecyclerView.ViewHolder(binding.root) {
        @SuppressLint("SetTextI18n")
        fun bind(country: CountryUiModel) {
            binding.countryName.text = country.name + ", "
            binding.countryRegion.text = country.region
            binding.countryCode.text = country.code
            binding.countryCapital.text = country.capital
        }
    }
}