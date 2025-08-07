package com.application.assignment_project_company.presentation.navgraph

/**
 * @Author: Umer Dev
 * @Created: 06/08/2025
 * @File: Screen.kt
 */
sealed class Route(val route: String) {
    object Home : Route("home")
    object Details : Route("details")
    object Search : Route("search")
}