package com.example.eagribusinessapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.eagribusinessapp.data.model.UserRole
import com.example.eagribusinessapp.data.repository.UserRepository
import com.example.eagribusinessapp.ui.auth.AuthViewModel
import com.example.eagribusinessapp.ui.auth.AuthViewModelFactory
import com.example.eagribusinessapp.ui.auth.LoginScreen
import com.example.eagribusinessapp.ui.auth.SignupScreen
import com.example.eagribusinessapp.ui.dashboard.DashboardScreen
import com.example.eagribusinessapp.ui.theme.EAgribusinessAppTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EAgribusinessAppTheme {
                val navController = rememberNavController()
                val application = application as AppApplication
                val userRepository = remember { UserRepository(application.database.userDao()) }
                val authViewModel: AuthViewModel = viewModel(factory = AuthViewModelFactory(userRepository))

                var currentUserId by remember { mutableStateOf<Long?>(null) }
                var currentUserRole by remember { mutableStateOf<UserRole?>(null) }
                val scope = rememberCoroutineScope()

                NavHost(navController = navController, startDestination = "login") {
                    composable("login") {
                        LoginScreen(
                            onLoginSuccess = { userId ->
                                scope.launch {
                                    val user = userRepository.getUserById(userId)
                                    currentUserId = userId
                                    currentUserRole = user?.role
                                    navController.navigate("dashboard") {
                                        popUpTo("login") { inclusive = true }
                                    }
                                }
                            },
                            onNavigateToSignup = { navController.navigate("signup") },
                            application = application
                        )
                    }
                    composable("signup") {
                        SignupScreen(
                            onSignupSuccess = { userId ->
                                scope.launch {
                                    val user = userRepository.getUserById(userId)
                                    currentUserId = userId
                                    currentUserRole = user?.role
                                    navController.navigate("dashboard") {
                                        popUpTo("signup") { inclusive = true }
                                    }
                                }
                            },
                            onNavigateToLogin = { navController.navigate("login") },
                            application = application
                        )
                    }
                    composable("dashboard") {
                        currentUserId?.let { userId ->
                            currentUserRole?.let { userRole ->
                                DashboardScreen(
                                    userId = userId,
                                    userRole = userRole,
                                    navController = navController,
                                    onLogout = {
                                        currentUserId = null
                                        currentUserRole = null
                                        navController.navigate("login") {
                                            popUpTo("dashboard") { inclusive = true }
                                        }
                                    }
                                )
                            }
                        }
                    }
                    composable("add_crop") {
                        currentUserId?.let { userId ->
                            AddCropListingScreen(
                                farmerId = userId,
                                onListingAdded = { navController.popBackStack() },
                                onBack = { navController.popBackStack() },
                                application = application
                            )
                        }
                    }
                    composable("browse") {
                        BrowseScreen(
                            onListingClick = { listing ->
                                navController.navigate("listing_details/${listing.id}")
                            },
                            application = application
                        )
                    }
                    composable("listing_details/{listingId}") { backStackEntry ->
                        val listingId = backStackEntry.arguments?.getString("listingId")?.toLongOrNull()
                        listingId?.let { id ->
                            // Fetch listing by ID
                            val cropListingRepository = CropListingRepository(application.database.cropListingDao())
                            val listing = cropListingRepository.getCropListingById(id)
                            if (listing != null) {
                                ListingDetailsScreen(
                                    listing = listing,
                                    onBack = { navController.popBackStack() },
                                    onContactFarmer = {
                                        // TODO: Implement contact farmer (e.g., open email or phone)
                                    }
                                )
                            } else {
                                Text("Listing not found")
                            }
                        }
                    }
                }
            }
        }
    }
}
