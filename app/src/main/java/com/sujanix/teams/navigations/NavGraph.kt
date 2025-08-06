package com.sujanix.teams.navigations

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.sujanix.teams.screens.AttendanceScreen
import com.sujanix.teams.screens.CameraScreen
import com.sujanix.teams.screens.ForgotPass
import com.sujanix.teams.screens.HomeScreen
import com.sujanix.teams.screens.ProfileScreen
import com.sujanix.teams.screens.RequestsScreen
import com.sujanix.teams.screens.TopHeader
import com.sujanix.teams.screens.Verification

@Composable
fun NavGraph(navController: NavHostController) {

    NavHost(navController = navController, startDestination = NavRoute.LoginScreen.path) {
        addForgotPasswordScreen(navController, this)
        addLoginScreen(navController, this)
//        addChangePassword(navController, this)
        addHomeScreen(navController, this)
        addProfileScreen(navController, this)
        addRequetsScreen(navController, this)
        addAttendanceScreen(navController, this)
        addCameraScreen(navController, this)
    }
}

@Composable
fun ScreenWithBottomBar(
    navController: NavHostController,
    content: @Composable () -> Unit
) {
    Scaffold(
        bottomBar = { BottomNavBar(navController) }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            content()
        }
    }
}

fun addForgotPasswordScreen(navController: NavHostController, navGrapBuilder: NavGraphBuilder) {
    navGrapBuilder.composable(route = NavRoute.ForgotPassword.path) {
        ForgotPass(
            onClickBackToLogin = {
                navController.navigate(NavRoute.LoginScreen.path)
            }
        )
    }
}

fun addLoginScreen(navController: NavHostController, navGrapBuilder: NavGraphBuilder) {
    navGrapBuilder.composable(route = NavRoute.LoginScreen.path) {
        TopHeader(
            navigateToForgotPassword = {
                navController.navigate(NavRoute.ForgotPassword.path)
            },
            navigateToHomeScreen = {
                navController.navigate(NavRoute.Home.path)
            }
        )
    }
}

//fun addChangePassword(navController: NavHostController, navGrapBuilder: NavGraphBuilder) {
//    navGrapBuilder.composable(route = NavRoute.ChangePassword.path) {
//        Verification()
//    }
//}

fun addHomeScreen(navController: NavHostController, navGraphBuilder: NavGraphBuilder) {
    navGraphBuilder.composable(route = NavRoute.Home.path) {
        ScreenWithBottomBar(navController) {
            HomeScreen(
                onClickCameraScreen = {
                    navController.navigate(NavRoute.CameraScreen.path)
                }
            )
        }
    }
}

fun addAttendanceScreen(navController: NavHostController, navGraphBuilder: NavGraphBuilder) {
    navGraphBuilder.composable(route = NavRoute.Attendance.path) {
        ScreenWithBottomBar(navController) {
            AttendanceScreen()
        }
    }
}

fun addRequetsScreen(navController: NavHostController, navGraphBuilder: NavGraphBuilder) {
    navGraphBuilder.composable(route = NavRoute.Requests.path) {
        ScreenWithBottomBar(navController) {
            RequestsScreen()
        }
    }
}

fun addProfileScreen(navController: NavHostController, navGraphBuilder: NavGraphBuilder) {
    navGraphBuilder.composable(route = NavRoute.Profile.path) {
        ScreenWithBottomBar(navController) {
            ProfileScreen()
        }
    }
}

fun addCameraScreen(navController: NavHostController, navGraphBuilder: NavGraphBuilder){
    navGraphBuilder.composable(route = NavRoute.CameraScreen.path){
        CameraScreen(navController)
    }
}
