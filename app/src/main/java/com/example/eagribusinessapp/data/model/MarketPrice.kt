package com.example.eagribusinessapp.data.model

data class MarketPrice(
    val cropName: String,
    val price: Double,
    val unit: String,
    val location: String? = null,
    val date: String
)
