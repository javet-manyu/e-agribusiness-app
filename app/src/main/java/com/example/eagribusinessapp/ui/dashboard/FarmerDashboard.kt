package com.example.eagribusinessapp.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.eagribusinessapp.data.model.CropListing
import com.example.eagribusinessapp.data.repository.CropListingRepository
import com.example.eagribusinessapp.AppApplication

@Composable
fun FarmerDashboard(userId: Long, onAddCrop: () -> Unit) {
    val application = remember { androidx.compose.ui.platform.LocalContext.current.applicationContext as AppApplication }
    val cropListingRepository = remember { CropListingRepository(application.database.cropListingDao()) }
    val viewModel: FarmerDashboardViewModel = viewModel(factory = FarmerDashboardViewModelFactory(cropListingRepository, userId))

    val listings by viewModel.listings.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("My Crop Listings", style = MaterialTheme.typography.headlineSmall)
            FloatingActionButton(onClick = onAddCrop) {
                Icon(Icons.Default.Add, contentDescription = "Add Crop")
            }
        }

        if (listings.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No listings yet. Add your first crop!")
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

@Composable
fun CropListingItem(listing: CropListing) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(listing.cropName, style = MaterialTheme.typography.titleMedium)
            Text("${listing.quantity} ${listing.unit} at $${listing.price}/${listing.unit}")
            Text("Type: ${listing.cropType}")
            listing.description?.let { Text(it) }
        }
    }
}
