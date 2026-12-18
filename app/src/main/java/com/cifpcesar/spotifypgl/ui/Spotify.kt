package com.cifpcesar.spotifypgl.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import com.cifpcesar.spotifypgl.navigation.Ruta
import com.cifpcesar.spotifypgl.ui.components.BottomBar
import com.cifpcesar.spotifypgl.ui.components.Dialogo
import com.cifpcesar.spotifypgl.ui.components.NavigationRail
import com.cifpcesar.spotifypgl.ui.components.TopBar
import com.cifpcesar.spotifypgl.ui.screens.PantallaHome
import com.cifpcesar.spotifypgl.ui.screens.PantallaReproductor
import com.cifpcesar.spotifypgl.ui.screens.PantallaAjustes
import com.cifpcesar.spotifypgl.viewmodel.PlayerViewModel

/**
 * Contenedor principal de la aplicación SoundLab.
 * 
 * Integra:
 * 1. Scaffold de Material 3 con la barra superior (TopAppBar) extendida en toda la parte superior.
 * 2. NavigationRail compacto alojado bajo la barra superior alineado con las pantallas.
 * 3. Gestión del ciclo de vida de ExoPlayer (pausar al pasar a segundo plano).
 * 4. Arquitectura desacoplada con ViewModel y State Hoisting.
 */
@Composable
fun Spotify(
    viewModel: PlayerViewModel = viewModel()
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()

    // Inicialización del reproductor ExoPlayer
    LaunchedEffect(Unit) {
        viewModel.initializePlayer(context)
    }

    // Pausar la reproducción al pasar la aplicación a segundo plano
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_PAUSE || event == Lifecycle.Event.ON_STOP) {
                viewModel.pausePlayback()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    val snackbarHostState = remember { SnackbarHostState() }

    // Esto es una corutina (un hilo) que se lanza cuando se cambie la variable de estado
    LaunchedEffect(uiState.mensaje) {
        uiState.mensaje?.let { message ->
            snackbarHostState.showSnackbar(message)
            viewModel.borrarMensaje()
        }
    }

    // Scaffold como contenedor principal para que TopAppBar ocupe todo el ancho superior
    Scaffold(
        topBar = {
            TopBar(
                onRestartPlaybackClick = {
                    viewModel.restartPlayback()
                },
                onAboutClick = {
                    viewModel.modificarDialogo(true)
                }
            )
        },
        bottomBar = {
            BottomBar(
                currentScreen = uiState.pantallaActual,
                onScreenSelected = { screen ->
                    viewModel.navegar(screen)
                }
            )
        },
        floatingActionButton = {
            // Escondo el FAB cuando este el snackbar o estemos en el reproductor
            AnimatedVisibility(
                visible = snackbarHostState.currentSnackbarData == null && uiState.pantallaActual != Ruta.Player,
                enter = fadeIn() + scaleIn(),
                exit = fadeOut() + scaleOut()
            ) {
                FloatingActionButton(
                    onClick = {
                        viewModel.navegar(Ruta.Player)
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.MusicNote,
                        contentDescription = "Ir al Reproductor"
                    )
                }
            }
        },
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }
    ) { innerPadding ->
        // En el contenido del Scaffold colocamos una Row donde NavigationRail se alinea
        // perfectamente justo debajo de la barra superior.
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // NavigationRail en modo compacto/contraído (alwaysShowLabel = false)
            NavigationRail(
                currentScreen = uiState.pantallaActual,
                onScreenSelected = { screen ->
                    viewModel.navegar(screen)
                },
                onAboutClick = {
                    viewModel.modificarDialogo(true)
                },
                alwaysShowLabel = false
            )

            // Contenido de la pantalla seleccionada
            Box(modifier = Modifier.weight(1f)) {
                when (uiState.pantallaActual) {
                    Ruta.Home -> PantallaHome(
                        isPlaying = uiState.isPlaying,
                        trackTitle = uiState.titulo,
                        artistName = uiState.artista,
                        onNavigateToPlayer = { viewModel.navegar(Ruta.Player) },
                        onTogglePlayPause = { viewModel.pausar() }
                    )
                    Ruta.Player -> PantallaReproductor(
                        isPlaying = uiState.isPlaying,
                        volume = uiState.volume,
                        trackTitle = uiState.titulo,
                        artistName = uiState.artista,
                        onTogglePlayPause = { viewModel.pausar() },
                        onRestartPlayback = { viewModel.restartPlayback() },
                        onStopPlayback = {
                            viewModel.pausePlayback()
                            viewModel.restartPlayback()
                        },
                        onVolumeChange = { newVolume -> viewModel.setVolume(newVolume) },
                        onNextTrack = { viewModel.siguienteCancion(context) },
                        onPreviousTrack = { viewModel.anteriorCancion(context) }
                    )
                    Ruta.Settings -> PantallaAjustes(
                        isLooping = uiState.isLooping,
                        onLoopingChange = { enabled -> viewModel.toggleLooping(enabled) }
                    )
                }
            }
        }
    }

    // Diálogo "Acerca de"
    if (uiState.abrirDialogo) {
        Dialogo(
            onDismissRequest = {
                viewModel.modificarDialogo(false)
            }
        )
    }
}
