package com.example.pr3.domain.usecase

import com.example.pr3.domain.repository.AuthRepository

class LoginUseCase(
    private val repository: AuthRepository
) {

    suspend operator fun invoke(
        username: String,
        password: String
    ) = repository.login(
        username,
        password
    )
}