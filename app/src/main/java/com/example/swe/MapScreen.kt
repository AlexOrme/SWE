package com.example.swe

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier

import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng

import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.rememberCameraPositionState

import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.rememberUpdatedMarkerState
@Composable
fun MapScreen() {

    val startingLocation = LatLng(51.3811, -2.3590)

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(
            startingLocation,
            12f
        )
    }

    GoogleMap(
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState
    ) {
        Marker(
            state = rememberUpdatedMarkerState(
                position = LatLng(51.38306, -2.35778)
            ),
            title = "Pulteney Weir",
            snippet = "Best for carp"
        )
    }
}
