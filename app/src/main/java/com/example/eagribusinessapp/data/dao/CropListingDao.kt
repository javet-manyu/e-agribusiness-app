package com.example.eagribusinessapp.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete
import com.example.eagribusinessapp.data.model.CropListing

@Dao
interface CropListingDao {
    @Insert
    suspend fun insertCropListing(cropListing: CropListing): Long

    @Update
    suspend fun updateCropListing(cropListing: CropListing)

    @Delete
    suspend fun deleteCropListing(cropListing: CropListing)

    @Query("SELECT * FROM crop_listings WHERE farmerId = :farmerId")
    suspend fun getCropListingsByFarmer(farmerId: Long): List<CropListing>

    @Query("SELECT * FROM crop_listings")
    suspend fun getAllCropListings(): List<CropListing>

    @Query("SELECT * FROM crop_listings WHERE cropType LIKE '%' || :cropType || '%' OR cropName LIKE '%' || :cropType || '%'")
    suspend fun searchCropListings(cropType: String): List<CropListing>

    @Query("SELECT * FROM crop_listings WHERE price BETWEEN :minPrice AND :maxPrice")
    suspend fun getCropListingsByPriceRange(minPrice: Double, maxPrice: Double): List<CropListing>

    @Query("SELECT * FROM crop_listings WHERE id = :id LIMIT 1")
    suspend fun getCropListingById(id: Long): CropListing?
}
