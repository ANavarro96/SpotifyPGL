# SoundLab 🎧 - Proyecto Didáctico Android (2º DAM)

**SoundLab** es una aplicación nativa Android desarrollada en **Kotlin**, **Jetpack Compose (Material 3)**, **Jetpack Media3 (ExoPlayer)** y arquitectura **ViewModel**.

Su objetivo es servir de material didáctico para los estudiantes de **2º de Desarrollo de Aplicaciones Multiplataforma (DAM)**, priorizando la legibilidad, la sencillez y la claridad en los conceptos frente a la complejidad arquitectónica.

---

## 🚀 Características Principales

1. **Reproducción de Audio Local**:
   - Control de reproducción: Iniciar (`play`), Pausar (`pause`), Volver al comienzo (`seekTo(0)`).
   - Ajuste de volumen dinámico mediante un `Slider`.
   - Modo de reproducción en bucle configurable desde Ajustes (`repeatMode`).
   - Pausa automática cuando la app pasa a segundo plano.

2. **Componentes de Material 3 y Scaffold**:
   - `NavigationRail`: Riel de navegación lateral permanente M3.
   - `topBar`: `TopAppBar` con título y menú contextual (`DropdownMenu`).
   - `bottomBar`: `NavigationBar` con tres destinos principales (Inicio, Reproductor, Ajustes).
   - `floatingActionButton`: Botón flotante para acceder rápidamente al reproductor.
   - `snackbarHost`: Mensajes informativos efímeros al realizar acciones.
   - `content`: Integración correcta del `innerPadding`.
   - `AlertDialog`: Cuadro de diálogo informativo ("Acerca de").

3. **Arquitectura y Estado**:
   - **ViewModel**: Instancia única del reproductor centralizada en `PlayerViewModel`.
   - **State Hoisting**: Elevación de estado y pasaje de lambdas en componentes Composables.
   - **Navegación por Estado**: Variable `AppScreen` sin librerías de navegación complejas.
   - **Previews**: Funciones `@Preview` para previsualizar todas las pantallas en Android Studio sin requerir una instancia activa del reproductor.

---

## 🎵 Conceptos Clave de ExoPlayer (Jetpack Media3)

Los 8 conceptos fundamentales de ExoPlayer están identificados en `PlayerViewModel.kt`:

1. **Creación del reproductor**:
   ```kotlin
   exoPlayer = ExoPlayer.Builder(context).build()
   ```
2. **Creación del MediaItem**:
   ```kotlin
   val rawUri = Uri.parse("android.resource://${context.packageName}/${R.raw.soundlab_demo}")
   val mediaItem = MediaItem.fromUri(rawUri)
   ```
3. **`setMediaItem()`**:
   ```kotlin
   exoPlayer?.setMediaItem(mediaItem)
   ```
4. **`prepare()`**:
   ```kotlin
   exoPlayer?.prepare()
   ```
5. **`play()`**:
   ```kotlin
   exoPlayer?.play()
   ```
6. **`pause()`**:
   ```kotlin
   exoPlayer?.pause()
   ```
7. **`seekTo()`**:
   ```kotlin
   exoPlayer?.seekTo(0) // Vuelve al comienzo (0 ms)
   ```
8. **`release()`**:
   ```kotlin
   exoPlayer?.release() // Liberación de decodificadores y memoria hardware
   ```

### Sincronización del Estado con `Player.Listener`
Se sincroniza el estado de la UI con la reproducción real utilizando un listener:
```kotlin
private val playerListener = object : Player.Listener {
    override fun onIsPlayingChanged(isPlaying: Boolean) {
        _uiState.update { it.copy(isPlaying = isPlaying) }
    }
    override fun onPlaybackStateChanged(playbackState: Int) {
        if (playbackState == Player.STATE_ENDED) {
            _uiState.update { it.copy(isPlaying = false) }
        }
    }
}
```

---

## 🏗️ Estructura del Scaffold y NavigationRail de Material 3

La interfaz de usuario combina `NavigationRail` y `Scaffold` (`SoundLabApp.kt`):

```
Row (fillMaxSize)
 ├── SoundLabNavigationRail (Navegación Lateral)
 └── Scaffold (weight 1f)
      ├── topBar: SoundLabTopAppBar
      │    ├── Título: "SoundLab"
      │    └── Icono Opciones -> DropdownMenu ("Reiniciar", "Acerca de")
      ├── bottomBar: SoundLabBottomBar
      │    └── NavigationBar (Inicio | Reproductor | Ajustes)
      ├── floatingActionButton
      │    └── FloatingActionButton (Acceso directo a Reproductor)
      ├── snackbarHost
      │    └── SnackbarHost (Muestra mensajes informativos)
      └── content (PaddingValues)
           ├── HomeScreen (Pantalla de Inicio)
           ├── PlayerScreen (Pantalla del Reproductor)
           └── SettingsScreen (Pantalla de Ajustes)
```

---

## 📁 Archivos de Audio

El proyecto incluye la referencia al recurso de audio en `res/raw/soundlab_demo.mp3`.

Para probar la reproducción con cualquier canción propia:
1. Copia tu archivo `.mp3` preferido.
2. Pégalo en la carpeta `app/src/main/res/raw/` renombrándolo como `soundlab_demo.mp3`.
3. Ejecuta la aplicación.

---

## 🛠️ Requisitos de Ejecución

- **Android Studio**: Ladybug / 2024.2+
- **JDK**: 11 o superior
- **Compile / Target SDK**: 35 / 37
- **Min SDK**: 24 (Android 7.0+)
