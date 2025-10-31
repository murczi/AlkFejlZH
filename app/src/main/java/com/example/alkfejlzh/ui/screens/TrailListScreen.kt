package com.example.alkfejlzh.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.alkfejlzh.model.Trail
import com.example.alkfejlzh.ui.TrailViewModel

@Composable
fun TrailListScreen(viewModel: TrailViewModel, onTrailClick: (Long) -> Unit) {
    val trails by viewModel.trails.collectAsState()

    LazyColumn {
        items(trails) {
            TrailListItem(trail = it, viewModel = viewModel, onTrailClick = onTrailClick)
        }
    }
}

@Composable
fun TrailListItem(trail: Trail, viewModel: TrailViewModel, onTrailClick: (Long) -> Unit) {
    val favoriteTrails by viewModel.favoriteTrails.collectAsState()
    val isFavorite = favoriteTrails.any { it.id == trail.id }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onTrailClick(trail.id) },
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = trail.name)
                Text(text = trail.location)
                Text(text = "${trail.distanceKm} km")
                Text(text = trail.difficulty)
            }
            if (isFavorite) {
                Icon(imageVector = Icons.Default.Favorite, contentDescription = "Favorite", tint = Color.Red)
            }
            Spacer(modifier = Modifier.width(8.dp))
        }
    }
}