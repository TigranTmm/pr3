package com.example.pr3.domain.usecase

import com.example.pr3.domain.repository.AuthRepository

class GetUsersUseCase(
    private val repository: AuthRepository
) {

    suspend operator fun invoke(
        token: String
    ) = repository.getUsers(token)
}