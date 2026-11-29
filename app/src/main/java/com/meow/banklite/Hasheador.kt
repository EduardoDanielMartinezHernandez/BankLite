package com.meow.banklite

import java.security.SecureRandom
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec

class Hasheador {

    fun crearSal(): ByteArray {
        val sal = ByteArray(16)
        SecureRandom().nextBytes(sal)
        return sal
    }

    fun hashear(password: String, sal: ByteArray): ByteArray {
        val spec = PBEKeySpec(password.toCharArray(), sal, 120000, 256)
        val fabrica = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
        return fabrica.generateSecret(spec).encoded
    }
}