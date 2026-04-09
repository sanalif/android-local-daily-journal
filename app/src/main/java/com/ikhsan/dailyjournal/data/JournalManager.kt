package com.ikhsan.dailyjournal.data

import android.content.Context
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

class JournalManager(private val context: Context) {

    // =========================
    // 💾 SIMPAN JURNAL
    // =========================
    fun saveEntry(title: String, content: String) {

        val timestamp = SimpleDateFormat(
            "yyyy-MM-dd_HH-mm-ss",
            Locale.getDefault()
        ).format(Date())

        val filename = "journal_${timestamp}.txt"

        val fullContent = """
            $title
            ${Date()}

            $content
        """.trimIndent()

        context.openFileOutput(filename, Context.MODE_PRIVATE).use {
            it.write(fullContent.toByteArray())
        }
    }

    // =========================
    // 📂 AMBIL SEMUA FILE JURNAL
    // =========================
    fun getAllEntries(): List<String> {

        return context.fileList()
            .filter { it.startsWith("journal_") }
            .sortedDescending() // terbaru di atas
    }

    // =========================
    // 📖 BACA ISI JURNAL
    // =========================
    fun readEntry(filename: String): String {

        return context.openFileInput(filename)
            .bufferedReader()
            .readText()
    }

    // =========================
    // 🗑 HAPUS JURNAL (OPSIONAL)
    // =========================
    fun deleteEntry(fileName: String): Boolean {
        return context.deleteFile(fileName)
    }

    fun updateEntry(oldFileName: String, newTitle: String, content: String) {
        val file = File(context.filesDir, oldFileName)
        file.writeText("$newTitle\n$content")
    }

    fun exportEntry(fileName: String): File? {
        return try {
            val file = File(context.filesDir, fileName)

            val exportDir = context.getExternalFilesDir(null)
            val exportFile = File(exportDir, fileName)

            file.copyTo(exportFile, overwrite = true)

            exportFile
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}