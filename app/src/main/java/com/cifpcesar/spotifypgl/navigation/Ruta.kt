package com.cifpcesar.spotifypgl.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * 
 * Permite tipar la navegación de forma segura (type-safe) mediante objetos sellados (data object).
 */
sealed interface Ruta {
    val title: String
    val icon: ImageVector

    data object Home : Ruta {
        override val title: String = "Inicio"
        override val icon: ImageVector = Icons.Default.Home
    }

    data object Player : Ruta {
        override val title: String = "Reproductor"
        override val icon: ImageVector = Icons.Default.GraphicEq
    }

    data object Settings : Ruta {
        override val title: String = "Ajustes"
        override val icon: ImageVector = Icons.Default.Settings
    }

    companion object {
        val entries: List<Ruta> = listOf(Home, Player, Settings)
    }
}
