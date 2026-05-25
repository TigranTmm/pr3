package com.example.pr3.presentation

import android.app.Application
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.pr3.data.AuthApi
import com.example.pr3.data.TokenManager
import com.example.pr3.data.repository.AuthRepositoryImpl
import com.example.pr3.di.NetworkModule
import com.example.pr3.domain.models.User
import com.example.pr3.domain.usecase.GetUsersUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class UsersViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository =
        AuthRepositoryImpl(
            AuthApi(NetworkModule.client)
        )

    private val useCase =
        GetUsersUseCase(repository)

    private val tokenManager =
        TokenManager(application)

    private val _users =
        MutableStateFlow<List<User>>(emptyList())

    val users =
        _users.asStateFlow()

    init {
        loadUsers()
    }

    private fun loadUsers() {

        viewModelScope.launch {

            val token =
                tokenManager.getToken().first()

            if (token != null) {

                _users.value =
                    useCase(token)
            }
        }
    }
}

@Composable
fun UsersScreen(
    navController: NavController,
    viewModel: UsersViewModel = viewModel()
) {

    val users by viewModel.users.collectAsState()

    LazyColumn {

        items(users) { user ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .clickable {

                        navController.navigate(
                            "detail/" +
                                    user.id + "/" +
                                    Uri.encode(user.firstName) + "/" +
                                    Uri.encode(user.lastName) + "/" +
                                    Uri.encode(user.email) + "/" +
                                    Uri.encode(user.image)
                        )
                    }
            ) {

                Row(
                    modifier = Modifier.padding(16.dp)
                ) {

                    AsyncImage(
                        model = user.image,
                        contentDescription = null,
                        modifier = Modifier.size(80.dp)
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {

                        Text(
                            "${user.firstName} ${user.lastName}"
                        )

                        Text(user.username)

                        Text(user.email)
                    }
                }
            }
        }
    }
}