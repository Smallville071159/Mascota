package com.example.mascotaapp

class Mascota(
    val nombre: String,
    val edad: Int,
    val tipo: String
) {

    fun mostrarInfo(): String {
        return "Nombre: $nombre\nEdad: $edad\nTipo: $tipo"
    }
}