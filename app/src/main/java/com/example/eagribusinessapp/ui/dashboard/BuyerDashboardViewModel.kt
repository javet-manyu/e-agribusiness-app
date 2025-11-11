package com.example.eagribusinessapp.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.eagribusinessapp.data.model.CropListing
import com.example.eagribusinessapp.data.repository.CropListingRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class BuyerDashboardViewModel(
    private val cropListingRepository: CropListingRepository
) : ViewModel() {

    private val _listings = MutableStateFlow<List<CropListing>>(emptyList())
    val listings: StateFlow<List<CropListing>> = _listings

    init {
        loadListings()
    }

    private fun loadListings() {
        viewModelScope.launch {
            _listings.value = cropListingRepository.getAllCropListings()
        }
    }
}

class BuyerDashboardViewModelFactory(
    private val cropListingRepository: CropListingRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BuyerDashboardViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return BuyerDashboardViewModel(cropListingRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
