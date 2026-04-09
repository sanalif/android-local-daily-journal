package com.ikhsan.dailyjournal.ui.main

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.ikhsan.dailyjournal.R
import com.ikhsan.dailyjournal.data.JournalManager
import com.ikhsan.dailyjournal.ui.write.WriteActivity
import com.ikhsan.dailyjournal.ui.read.ReadActivity
import com.ikhsan.dailyjournal.ui.setting.SettingActivity
import com.ikhsan.dailyjournal.utils.PrefManager

class MainActivity : AppCompatActivity() {

    private lateinit var journalManager: JournalManager
    private lateinit var adapter: JournalAdapter

    override fun onCreate(savedInstanceState: Bundle?) {

        val pref = PrefManager(this)

        // APPLY THEME (INI SUDAH BENAR)
        AppCompatDelegate.setDefaultNightMode(
            if (pref.isDarkMode())
                AppCompatDelegate.MODE_NIGHT_YES
            else
                AppCompatDelegate.MODE_NIGHT_NO
        )

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val userName = pref.getUserName()
        title = "Halo, ${userName ?: "User"}"

        journalManager = JournalManager(this)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        val fabAdd = findViewById<FloatingActionButton>(R.id.fabAdd)
        val btnSetting = findViewById<ImageButton>(R.id.btnSetting)
        val etSearch = findViewById<EditText>(R.id.etSearch)

        etSearch.addTextChangedListener(object : android.text.TextWatcher {
            override fun afterTextChanged(s: android.text.Editable?) {
                val keyword = s.toString().lowercase()

                val filtered = journalManager.getAllEntries().filter {
                    it.lowercase().contains(keyword)
                }

                adapter.updateList(filtered)
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        btnSetting.setOnClickListener {
            startActivity(Intent(this, SettingActivity::class.java))
        }

        adapter = JournalAdapter(
            journalManager.getAllEntries(),
            onClick = { fileName ->
                val intent = Intent(this, ReadActivity::class.java)
                intent.putExtra("file", fileName)
                startActivity(intent)
            },
            onDeleteClick = { fileName ->
                journalManager.deleteEntry(fileName)
                loadData()
            }
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        fabAdd.setOnClickListener {
            startActivity(Intent(this, WriteActivity::class.java))
        }

        fabAdd.setOnLongClickListener {
            startActivity(Intent(this, SettingActivity::class.java))
            true
        }
    }

    override fun onResume() {
        super.onResume()

        val pref = PrefManager(this)

        // update nama
        title = "Halo, ${pref.getUserName() ?: "User"}"

        // apply theme ulang
        AppCompatDelegate.setDefaultNightMode(
            if (pref.isDarkMode())
                AppCompatDelegate.MODE_NIGHT_YES
            else
                AppCompatDelegate.MODE_NIGHT_NO
        )

        loadData()
    }

    private fun loadData() {
        adapter.updateList(journalManager.getAllEntries())
    }
}