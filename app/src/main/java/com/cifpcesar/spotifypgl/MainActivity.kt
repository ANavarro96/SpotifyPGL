package com.cifpcesar.spotifypgl

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.cifpcesar.spotifypgl.ui.Spotify
import com.cifpcesar.spotifypgl.ui.theme.SpotifyPGLTheme

/**
 * Actividad Principal de la aplicación SoundLab.
 * 
 * Punto de entrada nativo Android que inicializa Jetpack Compose y activa EdgeToEdge.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SpotifyPGLTheme {
                Spotify()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SpotifyPreview() {
    SpotifyPGLTheme {
        Spotify()
    }
}
