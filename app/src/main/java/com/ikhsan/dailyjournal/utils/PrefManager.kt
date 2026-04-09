package com.ikhsan.dailyjournal.utils

import android.content.Context

class PrefManager(context: Context) {

    private val pref = context.getSharedPreferences("journal_pref", Context.MODE_PRIVATE)

    companion object {
        const val KEY_USER_NAME = "user_name"
        const val KEY_DARK_MODE = "dark_mode"
        const val KEY_FIRST_TIME = "first_time"
    }

    fun setUserName(name: String) {
        pref.edit().putString(KEY_USER_NAME, name).apply()
    }

    fun getUserName(): String? {
        return pref.getString(KEY_USER_NAME, null)
    }

    fun setDarkMode(enabled: Boolean) {
        pref.edit().putBoolean(KEY_DARK_MODE, enabled).apply()
    }

    fun isDarkMode(): Boolean {
        return pref.getBoolean(KEY_DARK_MODE, false)
    }

    fun isFirstTime(): Boolean {
        return pref.getBoolean(KEY_FIRST_TIME, true)
    }

    fun setNotFirstTime() {
        pref.edit().putBoolean(KEY_FIRST_TIME, false).apply()
    }

    fun clearAll() {
        pref.edit().clear().apply()
    }
}