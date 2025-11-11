package com.example.eagribusinessapp.data.repository

import com.example.eagribusinessapp.data.dao.CropListingDao
import com.example.eagribusinessapp.data.model.CropListing

class CropListingRepository(private val cropListingDao: CropListingDao) {

    suspend fun addCropListing(cropListing: CropListing): Long {
        return cropListingDao.insertCropListing(cropListing)
    }

    suspend fun updateCropListing(cropListing: CropListing) {
        cropListingDao.updateCropListing(cropListing)
    }

    suspend fun deleteCropListing(cropListing: CropListing) {
        cropListingDao.deleteCropListing(cropListing)
    }

    suspend fun getCropListingsByFarmer(farmerId: Long): List<CropListing> {
        return cropListingDao.getCropListingsByFarmer(farmerId)
    }

    suspend fun getAllCropListings(): List<CropListing> {
        return cropListingDao.getAllCropListings()
    }

    suspend fun getCropListingById(id: Long): CropListing? {
        return cropListingDao.getCropListingById(id)
    }

    suspend fun searchCropListings(query: String): List<CropListing> {
        return cropListingDao.searchCropListings(query)
    }

    suspend fun getCropListingsByPriceRange(minPrice: Double, maxPrice: Double): List<CropListing> {
        return cropListingDao.getCropListingsByPriceRange(minPrice, maxPrice)
    }

    suspend fun getCropListingById(id: Long): CropListing? {
        return cropListingDao.getCropListingById(id)
    }
}
