package com.application.assignment_project_company.presentation.home

/**
 * @Author: Umer Dev
 * @Created: 07/08/2025
 * @File: HomeAction.kt
 */
sealed class HomeAction {
    data class SelectCategory(val category: String) : HomeAction()
    object Refresh : HomeAction()
}
