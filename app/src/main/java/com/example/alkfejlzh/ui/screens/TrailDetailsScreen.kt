package com.example.alkfejlzh.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.alkfejlzh.R
import com.example.alkfejlzh.model.Trail
import com.example.alkfejlzh.ui.TrailViewModel

@Composable
fun TrailDetailsScreen(trailId: Long, viewModel: TrailViewModel) {
    var trail by remember { mutableStateOf<Trail?>(null) }
    val favoriteTrails by viewModel.favoriteTrails.collectAsState()

    LaunchedEffect(trailId) {
        trail = viewModel.getTrailById(trailId)
    }

    trail?.let { trail ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(text = trail.name)
            Text(text = trail.location)
            Text(text = "${trail.distanceKm} km")
            Text(text = trail.difficulty)
            Text(text = "${trail.elevationGain} m")
            Text(text = "${trail.durationHours} óra")
            Text(text = trail.description)

            Spacer(modifier = Modifier.height(16.dp))

            val isTrailFavorite = favoriteTrails.any { it.id == trail.id }

            Button(onClick = { viewModel.toggleFavorite(trail) }) {
                Text(
                    text = if (isTrailFavorite) stringResource(R.string.remove_from_favorites)
                    else stringResource(R.string.add_to_favorites)
                )
            }
        }
    }
}
