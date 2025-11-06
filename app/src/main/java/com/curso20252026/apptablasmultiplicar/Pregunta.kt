package com.example.tablas

data class Pregunta(
    val a: Int,
    val b: Int,
    var respuestaUsuario: Int? = null,
    var esCorrecta: Boolean? = null
) {
    fun esCorrecta(): Boolean = respuestaUsuario == a * b
}
