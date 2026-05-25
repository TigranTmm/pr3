package com.example.pr3.domain.repository

import com.example.pr3.domain.models.AuthResult
import com.example.pr3.domain.models.User

interface AuthRepository {

    suspend fun login(
        username: String,
        password: String
    ): AuthResult

    suspend fun getUsers(
        token: String
    ): List<User>

    suspend fun getUserById(
        id: Int,
        token: String
    ): User
}