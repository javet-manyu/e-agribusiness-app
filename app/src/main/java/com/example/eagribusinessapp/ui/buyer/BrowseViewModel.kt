package com.example.eagribusinessapp.ui.buyer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.eagribusinessapp.data.model.CropListing
import com.example.eagribusinessapp.data.repository.CropListingRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class BrowseViewModel(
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

class BrowseViewModelFactory(
    private val cropListingRepository: CropListingRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BrowseViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return BrowseViewModel(cropListingRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
