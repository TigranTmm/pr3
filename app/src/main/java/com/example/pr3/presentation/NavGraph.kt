package com.example.pr3.presentation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.compose.*

@Composable
fun NavGraph() {

    val navController =
        rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {

            LoginScreen(navController)
        }

        composable("users") {

            UsersScreen(navController)
        }

        composable(
            "detail/{id}/{firstName}/{lastName}/{email}/{image}"
        ) { backStack ->

            UserDetailScreen(

                navController = navController,

                firstName = Uri.decode(
                    backStack.arguments?.getString("firstName") ?: ""
                ),

                lastName = Uri.decode(
                    backStack.arguments?.getString("lastName") ?: ""
                ),

                email = Uri.decode(
                    backStack.arguments?.getString("email") ?: ""
                ),

                image = Uri.decode(
                    backStack.arguments?.getString("image") ?: ""
                )
            )
        }
    }
}