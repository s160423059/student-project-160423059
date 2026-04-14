package com.ferdinand.campusai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.ferdinand.campusai.data.repository.AuthRepository
import com.ferdinand.campusai.navigation.AppNavGraph
import com.ferdinand.campusai.navigation.Routes
import com.ferdinand.campusai.ui.theme.CampusAITheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val authRepository = AuthRepository()
        val startDestination = if (authRepository.isLoggedIn()) {
            Routes.DASHBOARD
        } else {
            Routes.LOGIN
        }

        setContent {
            CampusAITheme {
                val navController = rememberNavController()
                AppNavGraph(
                    navController = navController,
                    startDestination = startDestination
                )
            }
        }
    }
}