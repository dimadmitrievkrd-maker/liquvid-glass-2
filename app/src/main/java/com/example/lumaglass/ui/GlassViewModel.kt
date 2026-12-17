package com.example.lumaglass.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

/** UI state and user actions stay out of the composable tree. */
class GlassViewModel : ViewModel() {
    var darkTheme by mutableStateOf<Boolean?>(null)
        private set
    var selectedTab by mutableIntStateOf(0)
        private set
    var detailsVisible by mutableStateOf(false)
        private set

    fun toggleTheme(currentDarkTheme: Boolean) { darkTheme = !currentDarkTheme }
    fun selectTab(index: Int) { selectedTab = index.coerceIn(0, 2) }
    fun showDetails() { detailsVisible = true }
    fun hideDetails() { detailsVisible = false }
}
