package com.example.eagribusinessapp.ui.buyer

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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BrowseScreen(
    onListingClick: (CropListing) -> Unit,
    application: AppApplication
) {
    val cropListingRepository = remember { CropListingRepository(application.database.cropListingDao()) }
    val viewModel: BrowseViewModel = viewModel(factory = BrowseViewModelFactory(cropListingRepository))

    val listings by viewModel.listings.collectAsState()
    var searchQuery by remember { mutableStateOf("") }

    val filteredListings = listings.filter {
        it.cropName.contains(searchQuery, ignoreCase = true) ||
        it.cropType.contains(searchQuery, ignoreCase = true)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Browse Crops") }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Search by crop name or type") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )

            if (filteredListings.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No crops available matching your search.")
                }
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(filteredListings) { listing ->
                        CropListingItem(listing, onClick = { onListingClick(listing) })
                    }
                }
            }
        }
    }
}

@Composable
fun CropListingItem(listing: CropListing, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        onClick = onClick
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(listing.cropName, style = MaterialTheme.typography.titleMedium)
            Text("${listing.quantity} ${listing.unit} at $${listing.price}/${listing.unit}")
            Text("Type: ${listing.cropType}")
            listing.description?.let { Text(it) }
        }
    }
}
