package com.ikhsan.dailyjournal.ui.write

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.ikhsan.dailyjournal.R
import com.ikhsan.dailyjournal.data.JournalManager
import com.ikhsan.dailyjournal.utils.EncryptionUtil

private var fileName: String? = null

class WriteActivity : AppCompatActivity() {

    private var editFileName: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_write)

        val journalManager = JournalManager(this)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etContent = findViewById<EditText>(R.id.etContent)
        val btnSave = findViewById<Button>(R.id.btnSave)

        fileName = intent.getStringExtra("file")

        // 👉 CEK MODE EDIT
        editFileName = intent.getStringExtra("file")

        if (editFileName != null) {
            val content = journalManager.readEntry(editFileName!!)

            val lines = content.split("\n")
            if (lines.size >= 3) {
                etTitle.setText(lines[0])
                etContent.setText(lines.subList(2, lines.size).joinToString("\n"))
            }
        }

        btnSave.setOnClickListener {

            val title = etTitle.text.toString().trim()
            val content = etContent.text.toString().trim()

            // 🔥 DEBUG (biar tau kepanggil)
            Log.d("SAVE", "CLICKED")

            if (title.isEmpty()) {
                etTitle.error = "Judul wajib diisi"
                return@setOnClickListener
            }

            if (content.isEmpty()) {
                etContent.error = "Isi jurnal wajib diisi"
                return@setOnClickListener
            }

            val encryptedContent = EncryptionUtil.encrypt(content)

            if (fileName != null) {
                // EDIT
                journalManager.updateEntry(fileName!!, title, encryptedContent)
                Log.d("SAVE", "UPDATE")
            } else {
                // BARU
                journalManager.saveEntry(title, encryptedContent)
                Log.d("SAVE", "NEW ENTRY")
            }

            Toast.makeText(this, "Jurnal disimpan", Toast.LENGTH_SHORT).show()

            finish()
        }
    }
}