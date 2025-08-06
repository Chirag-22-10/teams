package com.sujanix.teams.screens

import android.location.Location
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.Circle
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import com.sujanix.teams.R
import com.sujanix.teams.googleMap.geoFenceLocation.getCenterLocation
import com.sujanix.teams.navigations.BottomNavBar

@Composable
fun HomeScreen(onClickCameraScreen: () -> Unit) {
    Column (modifier = Modifier.fillMaxSize().background(color = colorResource(R.color.colorBackgroundCurve)), horizontalAlignment = Alignment.CenterHorizontally){
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
        ) {
            GoogleOfficeMap()
            MapCurve(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
            )
            Spacer(modifier = Modifier.height(100.dp))

        }
        ClockInButton(onClickCameraScreen)
    }
}

@Composable
fun GoogleOfficeMap() {
    val blr = LatLng(12.959248401832127, 77.64686956210471)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(blr, 17f)
    }
    val markerState = remember { MarkerState(position = blr) }

    GoogleMap(
        modifier = Modifier
            .fillMaxWidth()
            .height(248.dp),
        cameraPositionState = cameraPositionState
    ) {
        Marker(
            state = markerState,
            title = "Bangalore Office",
            snippet = "Marker in Bangalore"
        )
    }
}

@Composable
fun MapCurve(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.curve_bg),
        contentDescription = "MapCurve",
        contentScale = ContentScale.FillWidth,
        modifier = modifier
            .fillMaxWidth()
            .height(80.dp)
    )
}
@Composable
fun ClockInButton(onClickCameraScreen : () -> Unit ) {


        Box(
            modifier = Modifier
                .size(200.dp)
                .clip(CircleShape)
                .background(
                    brush = Brush.verticalGradient(
                        listOf(Color(0xFF8F7FDE), Color(0xFF3C82E0))
                    )
                )
                .clickable { onClickCameraScreen() },
            contentAlignment = Alignment.Center

        ) {

            Text(
                text = "Clock In",
                color = Color.White,
                fontSize = 18.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
//            Icon(
//                imageVector = Icons.Default.AccessTime,
//                contentDescription = "Clock",
//                tint = Color.White,
//                modifier = Modifier.size(64.dp)
//            )
        }




}




