package com.ikhsan.dailyjournal.ui.setting

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.ikhsan.dailyjournal.R
import com.ikhsan.dailyjournal.ui.splash.SplashActivity
import com.ikhsan.dailyjournal.utils.PrefManager

class SettingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_setting)

        val pref = PrefManager(this)

        val etName = findViewById<EditText>(R.id.etName)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnReset = findViewById<Button>(R.id.btnReset)
        val switchDark = findViewById<Switch>(R.id.switchDark)

        // SET DATA AWAL
        etName.setText(pref.getUserName() ?: "")
        switchDark.isChecked = pref.isDarkMode()

        // 🔥 DARK MODE
        switchDark.setOnCheckedChangeListener { _, isChecked ->
            pref.setDarkMode(isChecked)

            AppCompatDelegate.setDefaultNightMode(
                if (isChecked)
                    AppCompatDelegate.MODE_NIGHT_YES
                else
                    AppCompatDelegate.MODE_NIGHT_NO
            )


        }

        // 🔥 SIMPAN NAMA
        btnSave.setOnClickListener {
            val name = etName.text.toString().trim()

            if (name.isNotEmpty()) {
                pref.setUserName(name)
                Toast.makeText(this, "Nama disimpan", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                etName.error = "Nama tidak boleh kosong"
            }
        }

        // 🔥 RESET
        btnReset.setOnClickListener {
            pref.clearAll()

            AppCompatDelegate.setDefaultNightMode(
                AppCompatDelegate.MODE_NIGHT_NO
            )

            startActivity(Intent(this, SplashActivity::class.java))
            finishAffinity()
        }
    }
}