package com.cifpcesar.spotifypgl.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.cifpcesar.spotifypgl.ui.theme.SpotifyPGLTheme

/**
 * TopAppBar de la aplicación SoundLab.
 * 
 * Muestra el parámetro topBar de Scaffold con:
 * - Título con el logotipo de la aplicación.
 * - Icono de opciones desplegable (DropdownMenu) con las acciones "Reiniciar reproducción" y "Acerca de".
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(
    onRestartPlaybackClick: () -> Unit,
    onAboutClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Estado local para controlar el despliegue del DropdownMenu
    var showMenu by remember { mutableStateOf(false) }

    TopAppBar(
        modifier = modifier,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.GraphicEq,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "SoundLab",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        actions = {
            IconButton(onClick = { showMenu = !showMenu }) {
                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "Opciones"
                )
            }

            // DropdownMenu desde el icono de opciones de la TopAppBar
            DropdownMenu(
                expanded = showMenu,
                onDismissRequest = { showMenu = false }
            ) {
                DropdownMenuItem(
                    text = { Text("Reiniciar reproducción") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Replay,
                            contentDescription = null
                        )
                    },
                    onClick = {
                        showMenu = false
                        onRestartPlaybackClick()
                    }
                )
                DropdownMenuItem(
                    text = { Text("Acerca de") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null
                        )
                    },
                    onClick = {
                        showMenu = false
                        onAboutClick()
                    }
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            titleContentColor = MaterialTheme.colorScheme.onSurface
        )
    )
}

@Preview(showBackground = true)
@Composable
fun SoundLabTopAppBarPreview() {
    SpotifyPGLTheme {
        TopBar(
            onRestartPlaybackClick = {},
            onAboutClick = {}
        )
    }
}
