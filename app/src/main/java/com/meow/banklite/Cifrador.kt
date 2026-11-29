package com.meow.banklite

import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

class Cifrador {
    private val alias = "banklite_clave"
    private val keyStore = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }

    private fun obtenerClave(): SecretKey {
        val existente = keyStore.getKey(alias, null) as? SecretKey
        if (existente != null) return existente

        val generador = KeyGenerator.getInstance(
            KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore"
        )
        val spec = KeyGenParameterSpec.Builder(
            alias,
            KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
        )
            .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
            .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
            .setKeySize(256)
            .build()
        generador.init(spec)
        return generador.generateKey()
    }

    fun cifrar(texto: String): String {
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, obtenerClave())
        val datos = cipher.doFinal(texto.toByteArray(Charsets.UTF_8))
        // el iv se guarda pegado al inicio de los datos
        return Base64.encodeToString(cipher.iv + datos, Base64.NO_WRAP)
    }

    fun descifrar(texto: String): String {
        val todo = Base64.decode(texto, Base64.NO_WRAP)
        val iv = todo.copyOfRange(0, 12)
        val datos = todo.copyOfRange(12, todo.size)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.DECRYPT_MODE, obtenerClave(), GCMParameterSpec(128, iv))
        return String(cipher.doFinal(datos), Charsets.UTF_8)
    }
}