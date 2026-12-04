package com.locklab.security.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Analyze : Screen("analyze")
    object Laboratory : Screen("laboratory")
    object Education : Screen("education")
    object Profile : Screen("profile")
}
