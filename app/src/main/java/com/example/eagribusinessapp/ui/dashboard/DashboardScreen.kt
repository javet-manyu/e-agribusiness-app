package com.example.eagribusinessapp.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import com.example.eagribusinessapp.data.model.UserRole

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    userId: Long,
    userRole: UserRole,
    navController: NavController,
    onLogout: () -> Unit
) {
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val menuItems = when (userRole) {
        UserRole.FARMER -> listOf(
            MenuItem("My Listings", Icons.Default.List, "farmer_listings"),
            MenuItem("Add Crop", Icons.Default.Add, "add_crop"),
            MenuItem("Sales", Icons.Default.ShoppingCart, "sales"),
            MenuItem("Market Prices", Icons.Default.TrendingUp, "market_prices")
        )
        UserRole.BUYER -> listOf(
            MenuItem("Browse", Icons.Default.Search, "browse"),
            MenuItem("My Orders", Icons.Default.Receipt, "orders"),
            MenuItem("Favorites", Icons.Default.Favorite, "favorites"),
            MenuItem("Market Prices", Icons.Default.TrendingUp, "market_prices")
        )
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Spacer(Modifier.height(16.dp))
                menuItems.forEach { item ->
                    NavigationDrawerItem(
                        icon = { Icon(item.icon, contentDescription = null) },
                        label = { Text(item.title) },
                        selected = false, // TODO: track selected item
                        onClick = {
                            when (item.route) {
                                "add_crop" -> navController.navigate("add_crop")
                                // TODO: Handle other routes
                            }
                            scope.launch { drawerState.close() }
                        }
                    )
                }
                Spacer(Modifier.weight(1f))
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.ExitToApp, contentDescription = null) },
                    label = { Text("Logout") },
                    selected = false,
                    onClick = {
                        onLogout()
                        scope.launch { drawerState.close() }
                    }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("E-Agribusiness") },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
                        }
                    }
                )
            }
        ) { padding ->
            Box(modifier = Modifier.padding(padding)) {
            // Placeholder content based on role
                when (userRole) {
                    UserRole.FARMER -> FarmerDashboard(userId) { navController.navigate("add_crop") }
                    UserRole.BUYER -> BuyerDashboard(userId) { navController.navigate("browse") }
                }
            }
        }
    }
}

data class MenuItem(val title: String, val icon: ImageVector, val route: String)
