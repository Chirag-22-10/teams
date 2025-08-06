package com.sujanix.teams.navigations

sealed class NavRoute(val path : String) {

    object LoginScreen : NavRoute("loginScreen")
    object ForgotPassword : NavRoute("forgotPassword")
    //object ChangePassword : NavRoute("changePassword")

    object Home : NavRoute("home")
    object Attendance : NavRoute("attendance")
    object Requests : NavRoute("requests")
    object Profile : NavRoute("profile")
    object CameraScreen : NavRoute("cameraScreen")

}