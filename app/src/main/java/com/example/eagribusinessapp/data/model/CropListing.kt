package com.example.eagribusinessapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "crop_listings")
data class CropListing(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val farmerId: Long,
    val cropName: String,
    val cropType: String,
    val price: Double,
    val quantity: Double,
    val unit: String, // e.g., kg, tons
    val description: String? = null,
    val imageUri: String? = null,
    val latitude: Double? = null,
    val longitude: Double? = null,
    val createdAt: Long = System.currentTimeMillis()
)
