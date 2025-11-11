package com.example.eagribusinessapp.ui.farmer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.eagribusinessapp.data.model.CropListing
import com.example.eagribusinessapp.data.repository.CropListingRepository
import kotlinx.coroutines.launch

class AddCropListingViewModel(
    private val cropListingRepository: CropListingRepository,
    private val farmerId: Long
) : ViewModel() {

    fun addCropListing(
        cropName: String,
        cropType: String,
        price: Double,
        quantity: Double,
        unit: String,
        description: String? = null,
        imageUri: String? = null,
        latitude: Double? = null,
        longitude: Double? = null
    ) {
        viewModelScope.launch {
            val cropListing = CropListing(
                farmerId = farmerId,
                cropName = cropName,
                cropType = cropType,
                price = price,
                quantity = quantity,
                unit = unit,
                description = description,
                imageUri = imageUri,
                latitude = latitude,
                longitude = longitude
            )
            cropListingRepository.addCropListing(cropListing)
        }
    }
}

class AddCropListingViewModelFactory(
    private val cropListingRepository: CropListingRepository,
    private val farmerId: Long
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AddCropListingViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AddCropListingViewModel(cropListingRepository, farmerId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
