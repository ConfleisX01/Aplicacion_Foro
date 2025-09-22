package com.example.foro.classes

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Route (
    val name: String,
    val route: String,
    val icon: ImageVector? = null
) {
    object Home: Route("Inicio", "home", Icons.Default.Home)
    object Forums: Route("Foros", "forums", Icons.Default.Favorite)
    object Information: Route("Información", "information", Icons.Default.Settings)
}
