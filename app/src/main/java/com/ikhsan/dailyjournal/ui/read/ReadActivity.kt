package com.ikhsan.dailyjournal.ui.read

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import com.ikhsan.dailyjournal.R
import com.ikhsan.dailyjournal.data.JournalManager
import com.ikhsan.dailyjournal.ui.write.WriteActivity
import com.ikhsan.dailyjournal.utils.EncryptionUtil

class ReadActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_read)

        val tvContent = findViewById<TextView>(R.id.tvContent)
        val btnEdit = findViewById<Button>(R.id.btnEdit)

        val fileName = intent.getStringExtra("file")
        val journalManager = JournalManager(this)

        if (fileName != null) {
            val encrypted = journalManager.readEntry(fileName)
            val content = EncryptionUtil.decrypt(encrypted)
            tvContent.text = content
        } else {
            tvContent.text = "File tidak ditemukan"
            btnEdit.isEnabled = false
            return
        }

        btnEdit.setOnClickListener {
            val intent = Intent(this, WriteActivity::class.java)
            intent.putExtra("file", fileName)
            startActivity(intent)
        }

        val file = journalManager.exportEntry(fileName)

        if (file != null) {
            val uri = FileProvider.getUriForFile(
                this,
                "${packageName}.provider",
                file
            )

            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_STREAM, uri)
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)

            startActivity(Intent.createChooser(intent, "Bagikan jurnal"))
        }
    }
}