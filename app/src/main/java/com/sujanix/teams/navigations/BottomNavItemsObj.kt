package com.sujanix.teams.navigations

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person

sealed class BottomNavItemsObj {
    object Home : BottomNavItems(NavRoute.Home.path.toString(), "Home",
        Icons.Default.Home
    )
    object Attendance : BottomNavItems(NavRoute.Attendance.path.toString(), "Attendance",
        Icons.Default.DateRange
    )
    object Requests : BottomNavItems(NavRoute.Requests.path.toString(), "Requests", Icons.Default.Home)
    object Profile : BottomNavItems(NavRoute.Profile.path.toString(), "Profile", Icons.Default.Person)

}