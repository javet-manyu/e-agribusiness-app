package com.example.eagribusinessapp.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.eagribusinessapp.data.model.CropListing
import com.example.eagribusinessapp.data.repository.CropListingRepository
import com.example.eagribusinessapp.AppApplication

@Composable
fun BuyerDashboard(userId: Long, onBrowse: () -> Unit) {
    val application = remember { androidx.compose.ui.platform.LocalContext.current.applicationContext as AppApplication }
    val cropListingRepository = remember { CropListingRepository(application.database.cropListingDao()) }
    val viewModel: BuyerDashboardViewModel = viewModel(factory = BuyerDashboardViewModelFactory(cropListingRepository))

    val listings by viewModel.listings.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Available Crops", style = MaterialTheme.typography.headlineSmall)
            IconButton(onClick = onBrowse) {
                Icon(Icons.Default.Search, contentDescription = "Browse")
            }
        }

        if (listings.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No crops available at the moment.")
            }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(listings) { listing ->
                    CropListingItem(listing)
                }
            }
        }
    }
}
