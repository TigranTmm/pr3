package com.example.pr3.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController

@Composable
fun LoginScreen(
    navController: NavController,
    viewModel: LoginViewModel = viewModel()
) {

    var username by remember {
        mutableStateOf("emilys")
    }

    var password by remember {
        mutableStateOf("emilyspass")
    }

    val loading by viewModel.loading.collectAsState()

    val error by viewModel.error.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        OutlinedTextField(
            value = username,
            onValueChange = {
                username = it
            },
            label = {
                Text("Username")
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
            },
            label = {
                Text("Password")
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {

                viewModel.login(
                    username,
                    password
                ) {

                    navController.navigate(
                        "users"
                    )
                }
            }
        ) {

            Text("Войти")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (loading) {

            CircularProgressIndicator()
        }

        if (error.isNotBlank()) {

            Text(error)
        }
    }
}