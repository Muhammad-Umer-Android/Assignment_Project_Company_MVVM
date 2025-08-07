package com.application.assignment_project_company.presentation.search

/**
 * @Author: Umer Dev
 * @Created: 07/08/2025
 * @File: SearchAction.kt
 */
sealed class SearchAction {
    data class OnQueryChange(val query: String) : SearchAction()
    object Search : SearchAction()
}
