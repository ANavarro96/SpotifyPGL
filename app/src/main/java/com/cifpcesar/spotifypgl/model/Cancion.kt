package com.cifpcesar.spotifypgl.model

import androidx.annotation.DrawableRes
import androidx.annotation.RawRes

/**
 * Modelo de datos que representa una canción
 *
 */
data class Cancion(
    val id: Int,
    val titulo: String,
    val artista: String,
    val audio: Int,
    val imagen: Int
)
