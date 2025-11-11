package com.example.eagribusinessapp.data.repository

import com.example.eagribusinessapp.data.dao.UserDao
import com.example.eagribusinessapp.data.model.User
import com.example.eagribusinessapp.data.model.UserRole

class UserRepository(private val userDao: UserDao) {

    suspend fun registerUser(user: User): Long {
        return userDao.insertUser(user)
    }

    suspend fun loginUser(email: String, password: String): User? {
        return userDao.getUserByEmailAndPassword(email, password)
    }

    suspend fun getUserById(id: Long): User? {
        return userDao.getUserById(id)
    }

    suspend fun getUsersByRole(role: UserRole): List<User> {
        return userDao.getUsersByRole(role)
    }
}
