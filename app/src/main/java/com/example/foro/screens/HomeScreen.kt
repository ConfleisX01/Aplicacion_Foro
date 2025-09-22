package com.example.foro.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.foro.components.Hero
import com.example.foro.components.SearchBar
import com.example.foro.components.Topics

@Composable
fun HomeScreen() {
    Column (
        modifier = Modifier.padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        SearchBar()
        Hero(
            title = "Todo sobre videojuegos",
            description = "Foros, reseñas, noticias y más, en un solo lugar."
        )
        Topics()
        Text("Foros populares")

    }
}