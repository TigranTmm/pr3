package com.example.pr3.presentation

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.pr3.data.AuthApi
import com.example.pr3.data.TokenManager
import com.example.pr3.data.repository.AuthRepositoryImpl
import com.example.pr3.di.NetworkModule
import com.example.pr3.domain.usecase.LoginUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository =
        AuthRepositoryImpl(
            AuthApi(NetworkModule.client)
        )

    private val useCase =
        LoginUseCase(repository)

    private val tokenManager =
        TokenManager(application)

    private val _loading =
        MutableStateFlow(false)

    val loading =
        _loading.asStateFlow()

    private val _error =
        MutableStateFlow("")

    val error =
        _error.asStateFlow()

    fun login(
        username: String,
        password: String,
        onSuccess: () -> Unit
    ) {

        viewModelScope.launch {

            _loading.value = true

            try {

                val result =
                    useCase(username, password)

                tokenManager.saveToken(
                    result.token
                )

                onSuccess()

            } catch (e: Exception) {

                _error.value =
                    e.message ?: "Error"
            }

            _loading.value = false
        }
    }
}