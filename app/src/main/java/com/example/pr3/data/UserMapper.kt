package com.example.pr3.data

import com.example.pr3.data.dto.LoginResponseDto
import com.example.pr3.data.dto.UserDto
import com.example.pr3.domain.models.AuthResult
import com.example.pr3.domain.models.User


fun UserDto.toDomain(): User {

    return User(
        id,
        firstName,
        lastName,
        username,
        email,
        image
    )
}

fun LoginResponseDto.toDomain(): AuthResult {

    return AuthResult(
        token = accessToken,
        user = User(
            id,
            firstName,
            lastName,
            username,
            email,
            image
        )
    )
}