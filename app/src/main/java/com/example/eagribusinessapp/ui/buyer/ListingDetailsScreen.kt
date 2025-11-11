package com.example.eagribusinessapp.ui.buyer

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.eagribusinessapp.data.model.CropListing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListingDetailsScreen(
    listing: CropListing,
    onBack: () -> Unit,
    onContactFarmer: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Crop Details") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Image
            listing.imageUri?.let { uri ->
                Image(
                    painter = rememberAsyncImagePainter(uri),
                    contentDescription = "Crop Image",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                )
            }

            // Details
            Text(listing.cropName, style = MaterialTheme.typography.headlineMedium)
            Text("Type: ${listing.cropType}", style = MaterialTheme.typography.titleMedium)
            Text("Price: $${listing.price} per ${listing.unit}", style = MaterialTheme.typography.titleMedium)
            Text("Quantity: ${listing.quantity} ${listing.unit}", style = MaterialTheme.typography.titleMedium)

            listing.description?.let { desc ->
                Text("Description:", style = MaterialTheme.typography.titleMedium)
                Text(desc)
            }

            // Location (if available)
            listing.latitude?.let { lat ->
                listing.longitude?.let { lng ->
                    Text("Location: $lat, $lng", style = MaterialTheme.typography.bodyMedium)
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = onContactFarmer,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Contact Farmer")
            }
        }
    }
}
