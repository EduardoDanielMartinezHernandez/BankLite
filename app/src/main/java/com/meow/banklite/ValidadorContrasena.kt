package com.meow.banklite

class ValidadorContrasena {
    private val prohibidas = listOf("123456", "password", "qwerty", "abc123")

    fun esValida(password: String): Boolean {
        if (password.length < 6) return false
        // se busca como texto normal, no como patrón
        val minusculas = password.lowercase()
        return prohibidas.none { minusculas.contains(it) }
    }
}