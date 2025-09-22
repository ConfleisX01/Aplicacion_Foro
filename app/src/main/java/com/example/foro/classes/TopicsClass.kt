package com.example.foro.classes

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.ui.graphics.vector.ImageVector

sealed class TopicsClass (
    val name: String,
    val icon: ImageVector? = null
) {
    object Action: TopicsClass("Accion", Icons.Default.Face)
    object Terror: TopicsClass("Terror", Icons.Default.Face)
    object Horror: TopicsClass("Horror", Icons.Default.Face)
    object Sandbox: TopicsClass("Sandbox", Icons.Default.Face)
    object Rpg: TopicsClass("RPG", Icons.Default.Face)
    object Adventure: TopicsClass("Aventura", Icons.Default.Face)

    companion object {
        val allTopics = listOf(
            Action,
            Terror,
            Horror,
            Sandbox,
            Rpg,
            Adventure
        )
    }
}