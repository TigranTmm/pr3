package com.example.pr3.data.repository

import com.example.pr3.data.AuthApi
import com.example.pr3.data.toDomain
import com.example.pr3.domain.models.AuthResult
import com.example.pr3.domain.models.User
import com.example.pr3.domain.repository.AuthRepository

class AuthRepositoryImpl(
    private val api: AuthApi
) : AuthRepository {

    override suspend fun login(
        username: String,
        password: String
    ): AuthResult {

        return api.login(
            username,
            password
        ).toDomain()
    }

    override suspend fun getUsers(
        token: String
    ): List<User> {

        return api.getUsers(token)
            .users
            .map { it.toDomain() }
    }

    override suspend fun getUserById(
        id: Int,
        token: String
    ): User {

        return api.getUserById(
            id,
            token
        ).toDomain()
    }
}