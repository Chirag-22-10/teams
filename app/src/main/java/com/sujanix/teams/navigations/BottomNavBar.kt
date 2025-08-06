package com.sujanix.teams.navigations

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun BottomNavBar(navController: NavController) {

    val BottomNavItems = listOf(BottomNavItemsObj.Home,BottomNavItemsObj.Attendance
        ,BottomNavItemsObj.Requests, BottomNavItemsObj.Profile)

    val navBackStackEntry by navController.currentBackStackEntryAsState()

    val currentRoute = navBackStackEntry?.destination?.route

    var selectedItem = BottomNavItems.indexOfFirst { it.path == currentRoute }

    var selectedNavItem by rememberSaveable {
        mutableStateOf(if (selectedItem >= 0) selectedItem else 0)
    }
    Surface(
        tonalElevation = 4.dp,
        modifier = Modifier.height(110.dp).navigationBarsPadding()
    ) {
        NavigationBar {
            BottomNavItems.forEachIndexed { index, item ->
                NavigationBarItem(
                    selected = selectedItem == index,
                    onClick = {
                        selectedNavItem = index

                        val route = item.path

                        navController.navigate(route) {
                            navController.graph.startDestinationRoute?.let { route ->
                                popUpTo(route) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    },
                    icon = { Icon(imageVector = item.icon, contentDescription = item.title) },
                    label = { Text(item.title) }
                )
            }
        }
    }
}