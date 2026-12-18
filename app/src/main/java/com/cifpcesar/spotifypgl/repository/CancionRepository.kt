package com.cifpcesar.spotifypgl.repository

import com.cifpcesar.spotifypgl.R
import com.cifpcesar.spotifypgl.model.Cancion

/**
 * Repositorio didáctico de canciones.
 * 
 * Simula una fuente de datos o base de datos local mediante un listado hardcodeado de objetos Cancion.
 */
class CancionRepository {

    /**
     * Listado simulado de la base de datos de canciones.
     */
    private val listaCanciones: List<Cancion> = listOf(
        Cancion(
            id = 1,
            titulo = "Ojalá creer en algo",
            artista = "Tenso",
            audio = R.raw.tenso,
            imagen = R.drawable.tenso
        )
    )

    /**
     * Devuelve todas las canciones disponibles en el repositorio.
     */
    fun obtenerCanciones(): List<Cancion> {
        return listaCanciones
    }

    /**
     * Devuelve una canción según su ID.
     */
    fun obtenerCancionPorId(id: Int): Cancion? {
        return listaCanciones.find { it.id == id }
    }
}
