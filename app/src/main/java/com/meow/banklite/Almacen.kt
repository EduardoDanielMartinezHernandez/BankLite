package com.meow.banklite

import android.content.Context
import android.util.Base64
import java.security.MessageDigest
import java.util.UUID

class Almacen(context: Context) {
    private val prefs = context.getSharedPreferences("banklite", Context.MODE_PRIVATE)
    private val hasheador = Hasheador()
    private val cifrador = Cifrador()

    fun guardarUsuario(usuario: String, password: String) {
        val sal = hasheador.crearSal()
        val hash = hasheador.hashear(password, sal)
        prefs.edit()
            .putString("usuario", usuario)
            .putString("sal", Base64.encodeToString(sal, Base64.NO_WRAP))
            .putString("hash", Base64.encodeToString(hash, Base64.NO_WRAP))
            .apply()
    }

    fun usuarioValido(usuario: String, password: String): Boolean {
        val salGuardada = prefs.getString("sal", null) ?: return false
        val hashGuardado = prefs.getString("hash", null) ?: return false
        if (prefs.getString("usuario", "") != usuario) return false

        val sal = Base64.decode(salGuardada, Base64.NO_WRAP)
        val hashNuevo = hasheador.hashear(password, sal)
        val hashViejo = Base64.decode(hashGuardado, Base64.NO_WRAP)
        return MessageDigest.isEqual(hashNuevo, hashViejo)
    }

    fun guardarSesion(usuario: String) {
        prefs.edit()
            .putString("sesion_usuario", cifrador.cifrar(usuario))
            .putString("sesion_token", cifrador.cifrar(UUID.randomUUID().toString()))
            .putString("sesion_saldo", cifrador.cifrar("15000.50"))
            .apply()
    }

    fun leerSaldo(): String {
        val cifrado = prefs.getString("sesion_saldo", null) ?: return ""
        return cifrador.descifrar(cifrado)
    }
}