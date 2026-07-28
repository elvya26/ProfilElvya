package com.example.profilelvya

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.profilelvya.screens.*
import com.example.profilelvya.ui.theme.ProfilElvyaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var isDarkMode by rememberSaveable { mutableStateOf(false) }

            ProfilElvyaTheme(darkTheme = isDarkMode) {
                val navController = rememberNavController()
                val defaultNim = "220101001"

                NavHost(
                    navController = navController,
                    startDestination = "beranda/$defaultNim",
                    modifier = Modifier.fillMaxSize()
                ) {
                    composable(
                        route = "beranda/{nim}",
                        arguments = listOf(navArgument("nim") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val nim = backStackEntry.arguments?.getString("nim") ?: defaultNim
                        BerandaScreen(
                            nim = nim,
                            onNavigateToProfile = {
                                navController.navigate("profile/$nim")
                            },
                            onNavigateToNilai = {
                                navController.navigate("daftar_nilai/$nim")
                            }
                        )
                    }
                    composable(
                        route = "profile/{nim}",
                        arguments = listOf(navArgument("nim") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val nim = backStackEntry.arguments?.getString("nim") ?: defaultNim
                        ProfileScreen(
                            nim = nim,
                            onBack = { navController.popBackStack() },
                            isDarkMode = isDarkMode,
                            onDarkModeToggle = { isDarkMode = it }
                        )
                    }
                    composable(
                        route = "daftar_nilai/{nim}",
                        arguments = listOf(navArgument("nim") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val nim = backStackEntry.arguments?.getString("nim") ?: defaultNim
                        DaftarNilaiScreen(
                            nim = nim,
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
