package com.example.eagribusinessapp.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.eagribusinessapp.data.model.CropListing
import com.example.eagribusinessapp.data.repository.CropListingRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FarmerDashboardViewModel(
    private val cropListingRepository: CropListingRepository,
    private val farmerId: Long
) : ViewModel() {

    private val _listings = MutableStateFlow<List<CropListing>>(emptyList())
    val listings: StateFlow<List<CropListing>> = _listings

    init {
        loadListings()
    }

    private fun loadListings() {
        viewModelScope.launch {
            _listings.value = cropListingRepository.getCropListingsByFarmer(farmerId)
        }
    }
}

class FarmerDashboardViewModelFactory(
    private val cropListingRepository: CropListingRepository,
    private val farmerId: Long
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(FarmerDashboardViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return FarmerDashboardViewModel(cropListingRepository, farmerId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
