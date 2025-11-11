package com.example.eagribusinessapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val email: String,
    val password: String, // In production, hash this
    val role: UserRole,
    val phone: String? = null,
    val location: String? = null
)

enum class UserRole {
    FARMER,
    BUYER
}
