package com.ikhsan.dailyjournal.ui.splash

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.ikhsan.dailyjournal.R
import com.ikhsan.dailyjournal.ui.main.MainActivity
import com.ikhsan.dailyjournal.utils.PrefManager


class SetupActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_setup)

        val pref = PrefManager(this)

        val etName = findViewById<EditText>(R.id.etName)
        val btnSave = findViewById<Button>(R.id.btnSave)



        btnSave.setOnClickListener {

            val name = etName.text.toString()

            pref.setUserName(name)
            pref.setNotFirstTime()

            if (name.isNotEmpty()) {
                pref.setUserName(name)
                pref.setNotFirstTime()   // ❗ PENTING

                startActivity(Intent(this, MainActivity::class.java))
                finish()
            } else {
                etName.error = "Nama tidak boleh kosong"
            }
        }
    }
}