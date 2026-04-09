package com.ikhsan.dailyjournal.utils

object EncryptionUtil {

    private const val KEY = "ikhsan_key" // bebas, tapi jangan kosong

    fun encrypt(text: String): String {
        val result = StringBuilder()

        for (i in text.indices) {
            val keyChar = KEY[i % KEY.length]
            val encryptedChar = text[i].code xor keyChar.code
            result.append(encryptedChar.toChar())
        }

        return result.toString()
    }

    fun decrypt(text: String): String {
        // XOR itu simetris → decrypt = encrypt lagi
        return encrypt(text)
    }
}