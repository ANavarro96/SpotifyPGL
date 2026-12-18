package com.cifpcesar.spotifypgl.ui.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.cifpcesar.spotifypgl.navigation.Ruta
import com.cifpcesar.spotifypgl.ui.theme.SpotifyPGLTheme

/**
 * NavigationRail compacto de la aplicación SoundLab.
 * 
 * Permite una navegación lateral discreta y alineada perfectamente debajo de la barra superior.
 * El parámetro [alwaysShowLabel] permite contraer el riel para mostrar únicamente los iconos
 * o expandirlo con etiquetas de texto.
 */
@Composable
fun NavigationRail(
    currentScreen: Ruta,
    onScreenSelected: (Ruta) -> Unit,
    onAboutClick: () -> Unit,
    modifier: Modifier = Modifier,
    alwaysShowLabel: Boolean = false
) {
    NavigationRail(
        modifier = modifier
    ) {
        // Destinos de navegación principales
        Ruta.entries.forEach { screen ->
            NavigationRailItem(
                selected = screen == currentScreen,
                onClick = { onScreenSelected(screen) },
                icon = {
                    Icon(
                        imageVector = screen.icon,
                        contentDescription = screen.title
                    )
                },
                label = { Text(screen.title) },
                alwaysShowLabel = alwaysShowLabel
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        // Ítem informativo "Acerca de"
        NavigationRailItem(
            selected = false,
            onClick = onAboutClick,
            icon = {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = "Acerca de"
                )
            },
            label = { Text("Info") },
            alwaysShowLabel = alwaysShowLabel
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SoundLabNavigationRailPreview() {
    SpotifyPGLTheme {
        NavigationRail(
            currentScreen = Ruta.Home,
            onScreenSelected = {},
            onAboutClick = {},
            alwaysShowLabel = false
        )
    }
}
