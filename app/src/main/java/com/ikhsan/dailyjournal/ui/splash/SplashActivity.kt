package com.ikhsan.dailyjournal.ui.splash

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.ikhsan.dailyjournal.ui.main.MainActivity
import com.ikhsan.dailyjournal.utils.PrefManager


class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        val pref = PrefManager(this)

        // APPLY THEME DARI PREF (WAJIB DI AWAL)
        AppCompatDelegate.setDefaultNightMode(
            if (pref.isDarkMode())
                AppCompatDelegate.MODE_NIGHT_YES
            else
                AppCompatDelegate.MODE_NIGHT_NO
        )

        super.onCreate(savedInstanceState)

        val next = if (pref.isFirstTime()) {
            SetupActivity::class.java
        } else {
            MainActivity::class.java
        }

        startActivity(Intent(this, next))
        finish()
    }
}