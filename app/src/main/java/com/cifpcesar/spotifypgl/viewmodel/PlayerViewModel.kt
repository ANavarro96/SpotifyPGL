package com.cifpcesar.spotifypgl.viewmodel

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.cifpcesar.spotifypgl.R
import com.cifpcesar.spotifypgl.model.Cancion
import com.cifpcesar.spotifypgl.navigation.Ruta
import com.cifpcesar.spotifypgl.repository.CancionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Estado de la interfaz de usuario para la aplicación SoundLab.
 */
data class PlayerUiState(
    val pantallaActual: Ruta = Ruta.Home,
    val isPlaying: Boolean = false,
    val volume: Float = 0.8f,
    val isLooping: Boolean = false,
    val abrirDialogo: Boolean = false,
    val titulo: String = "Ojalá creer en algo",
    val artista: String = "Tenso",
    val mensaje: String? = null,
    // TODO: Aquí os dejo algunos de los atributos que tenéis que usar (TENDRÉIS QUE AÑADIR MÁS)
    val listaCanciones: List<Cancion> = emptyList()
)

class PlayerViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(PlayerUiState())
    val uiState: StateFlow<PlayerUiState> = _uiState.asStateFlow()

    // El repo de las canciones
    private val repositorioCanciones = CancionRepository()

    // Instancia única del reproductor ExoPlayer
    private var exoPlayer: ExoPlayer? = null

    // Listener para sincronizar los eventos de ExoPlayer con el estado de la UI
    private val playerListener = object : Player.Listener {

        override fun onIsPlayingChanged(isPlaying: Boolean) {
            // actualizamos el estado automáticamente
            _uiState.update { it.copy(isPlaying = isPlaying) }
        }

        override fun onPlaybackStateChanged(playbackState: Int) {
            if (playbackState == Player.STATE_ENDED) {
                _uiState.update { it.copy(isPlaying = false) }
            }
        }
    }

    /**
     * Inicializa el reproductor ExoPlayer.
     * 
     * Los pasos son
     * 1. Crear el reproductor con ExoPlayer.Builder
     * 2. Crear el MediaItem desde res/raw/soundlab_demo.mp3
     * 3. Lo asignamos con setMediaItem()
     * 4. Lo preparamos con prepare()
     */
    fun initializePlayer(context: Context) {
        if (exoPlayer != null) return

        // 1: Creamos el objeto exoPlayer
        exoPlayer = ExoPlayer.Builder(context).build().apply {
            addListener(playerListener)
            volume = _uiState.value.volume
            repeatMode =
                if (_uiState.value.isLooping) Player.REPEAT_MODE_ONE else Player.REPEAT_MODE_OFF
        }

        // 2: Creación de un MediaItem apuntando a LA CANCIÓN (en local en este caso)
        val rawUri =
            Uri.parse("android.resource://${context.packageName}/${R.raw.tenso}")
        val mediaItem = MediaItem.fromUri(rawUri)

        //  3: setMediaItem() - le ponemos la canción
        exoPlayer?.setMediaItem(mediaItem)

        // 4: prepare() - le decimos que la cargue
        exoPlayer?.prepare()
    }

    /**
     * CONCEPTOS EXOPLAYER - 5 y 6: play() y pause()
     * Alterna la reproducción entre iniciar/reanudar y pausar.
     */
    fun pausar() {
        val player = exoPlayer ?: return
        if (player.isPlaying) {
            player.pause()
        } else {
            player.play()
        }
    }

    /**
     * CONCEPTOS EXOPLAYER - 5: play()
     */
    fun playPlayback() {
        // CONCEPTOS EXOPLAYER - 5: play()
        exoPlayer?.play()
    }

    /**
     * CONCEPTOS EXOPLAYER - 6: pause()
     */
    fun pausePlayback() {
        // CONCEPTOS EXOPLAYER - 6: pause()
        exoPlayer?.pause()
    }

    /**
     * CONCEPTOS EXOPLAYER - 7: seekTo()
     * Reinicia la reproducción colocándose en la posición 0 ms.
     */
    fun restartPlayback() {
        val player = exoPlayer ?: return
        player.seekTo(0)
        player.play()
        cambiarMensaje("Reproducción reiniciada al comienzo")
    }

    /**
     * Ajusta el volumen del reproductor.
     */
    fun setVolume(newVolume: Float) {
        _uiState.update { it.copy(volume = newVolume) }
        exoPlayer?.volume = newVolume
    }

    /**
     * Activa o desactiva la reproducción en bucle mediante repeatMode.
     */
    fun toggleLooping(enabled: Boolean) {
        _uiState.update { it.copy(isLooping = enabled) }
        exoPlayer?.repeatMode = if (enabled) Player.REPEAT_MODE_ONE else Player.REPEAT_MODE_OFF
        val msg = if (enabled) "Modo bucle activado" else "Modo bucle desactivado"
        cambiarMensaje(msg)
    }

    /**
     * Navegación básica cambiando el estado de la pantalla actual.
     */
    fun navegar(screen: Ruta) {
        _uiState.update { it.copy(pantallaActual = screen) }
    }

    /**
     * Controla la visibilidad del AlertDialog "Acerca de".
     */
    fun modificarDialogo(visible: Boolean) {
        _uiState.update { it.copy(abrirDialogo = visible) }
    }

    /**
     * Establece un mensaje efímero para mostrar en Snackbar.
     */
    fun cambiarMensaje(message: String?) {
        _uiState.update { it.copy(mensaje = message) }
    }

    fun borrarMensaje() {
        _uiState.update { it.copy(mensaje = null) }
    }

    /**
     * CONCEPTOS EXOPLAYER - 8: release()
     * Libera los recursos de ExoPlayer.
     */
    fun liberarRecursos() {
        // CONCEPTOS EXOPLAYER - 8: release()
        exoPlayer?.removeListener(playerListener)
        exoPlayer?.release()
        exoPlayer = null
    }

    override fun onCleared() {
        super.onCleared()
        liberarRecursos()
    }



    /**
     * TODO PARA CLASE POR LOS ALUMNOS:
     * Carga la lista de canciones desde el repositorio.
     */
    fun cargarCanciones() {
        // TODO
        // 1. Obtener todas las canciones del repo
        // 2. Actualizar el _uiState con la lista y la canción actual por defecto
    }

    /**
     * TODO
     * Cargar y reproducir una canción específica recibida del repositorio.
     */
    fun reproducirCancion(context: Context, cancion: Cancion) {
        // TODO:
        // 1. Crear la URI del audio
        // 2. Crear MediaItem
        // 3. Asignar y preparar
        // 4. Iniciar reproducción
        // 5. Actualizar el estado con el título, artista y cancionActual
    }

    /**
     * PENDIENTE PARA HACER EN CLASE POR LOS ALUMNOS:
     * Cabecera de la función para pasar a la siguiente canción del repositorio.
     */
    fun siguienteCancion(context: Context) {
        // TODO
        // 1. Calcular el siguiente índice
        // 2. Obtener la canción siguiente de listaCanciones
        // 3. Llamar a reproducirCancion(context, siguienteCancion)
        cambiarMensaje("Siguiente canción (Pendiente de implementar en clase)")
    }

    /**
     * PENDIENTE PARA HACER EN CLASE POR LOS ALUMNOS:
     * Cabecera de la función para volver a la canción anterior del repositorio.
     */
    fun anteriorCancion(context: Context) {
        // TODO (Alumnos 2º DAM):
        // 1. Calcular el índice anterior
        // 2. Obtener la canción anterior de listaCanciones
        // 3. Llamar a reproducirCancion(context, cancionAnterior)
        cambiarMensaje("Canción anterior (Pendiente de implementar en clase)")
    }

}
