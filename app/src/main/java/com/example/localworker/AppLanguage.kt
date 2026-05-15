package com.example.localworker

object AppLanguage {

    var isKannada = false

    fun setLanguage(value: Boolean) {
        isKannada = value
    }

    fun text(en: String, kn: String): String {
        return if (isKannada) kn else en
    }
}