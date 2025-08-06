package com.sujanix.teams.googleMap

import android.location.Location
import com.google.android.gms.maps.model.LatLng

object geoFenceLocation {
    private val allowedPoints = listOf(
        LatLng(12.959248401832127, 77.64686956210471),
        LatLng(12.959028834752914, 77.64667644305581),
        LatLng(12.95882233696544, 77.6466630320104),
        LatLng(12.958678572582116, 77.6469312529128),
        LatLng(12.958655047493068, 77.64722629590409),
        LatLng(12.958856317625859, 77.64733358426531),
        LatLng(12.959141232210058, 77.6473657707732),
        LatLng(12.959264085187428, 77.64717265172436),
        LatLng(12.959287610218908, 77.64714046521465)
    )

    fun isInsideOfficeArea(currentLocation: Location): Boolean {
        return allowedPoints.any { point ->
            val result = FloatArray(1)
            Location.distanceBetween(
                currentLocation.latitude,
                currentLocation.longitude,
                point.latitude,
                point.longitude,
                result
            )
            result[0] <= 100
        }
    }

    fun getCenterLocation(): LatLng {
        return allowedPoints.firstOrNull()
            ?: LatLng(12.959248401832127, 77.64686956210471)
    }
}