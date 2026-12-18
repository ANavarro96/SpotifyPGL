package com.cifpcesar.spotifypgl.ui.components

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.cifpcesar.spotifypgl.navigation.Ruta
import com.cifpcesar.spotifypgl.ui.theme.SpotifyPGLTheme

/**
 * NavigationBar para el parámetro bottomBar del Scaffold.
 * 
 * Permite cambiar entre los tres destinos principales de la aplicación:
 * - Inicio
 * - Reproductor
 * - Ajustes
 */
@Composable
fun BottomBar(
    currentScreen: Ruta,
    onScreenSelected: (Ruta) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(modifier = modifier) {
        Ruta.entries.forEach { screen ->
            val isSelected = screen == currentScreen
            NavigationBarItem(
                selected = isSelected,
                onClick = { onScreenSelected(screen) },
                icon = {
                    Icon(
                        imageVector = screen.icon,
                        contentDescription = screen.title
                    )
                },
                label = { Text(screen.title) }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SoundLabBottomBarPreview() {
    SpotifyPGLTheme {
        BottomBar(
            currentScreen = Ruta.Player,
            onScreenSelected = {}
        )
    }
}
