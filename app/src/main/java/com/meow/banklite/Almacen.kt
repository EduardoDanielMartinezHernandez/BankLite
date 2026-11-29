package com.meow.banklite

import android.content.Context

class Almacen(context: Context) {
    private val prefs = context.getSharedPreferences("banklite", Context.MODE_PRIVATE)

    fun guardarUsuario(usuario: String, password: String) {
        prefs.edit()
            .putString("usuario", usuario)
            .putString("password", password)
            .apply()
    }

    fun usuarioValido(usuario: String, password: String): Boolean {
        return prefs.getString("usuario", "") == usuario &&
                prefs.getString("password", "") == password
    }

    fun guardarSesion(usuario: String) {
        prefs.edit()
            .putString("sesion_usuario", usuario)
            .putString("sesion_token", "tok_" + System.currentTimeMillis())
            .putString("sesion_saldo", "15000.50")
            .apply()
    }
}