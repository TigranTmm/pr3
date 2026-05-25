package com.example.pr3.presentation

import android.app.Application
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.pr3.data.TokenManager
import kotlinx.coroutines.launch

class UserDetailViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val tokenManager =
        TokenManager(application)

    fun logout(
        onLogout: () -> Unit
    ) {

        viewModelScope.launch {

            tokenManager.clearToken()

            onLogout()
        }
    }
}

@Composable
fun UserDetailScreen(
    navController: NavController,
    firstName: String,
    lastName: String,
    email: String,
    image: String,
    viewModel: UserDetailViewModel = viewModel()
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        AsyncImage(
            model = image,
            contentDescription = null,
            modifier = Modifier.size(250.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "$firstName $lastName"
        )

        Text(email)

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {

                viewModel.logout {

                    navController.navigate(
                        "login"
                    ) {
                        popUpTo(0)
                    }
                }
            }
        ) {

            Text("Выйти")
        }
    }
}