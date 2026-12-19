package com.example.simplenotes.util

import android.content.ContentValues
import android.content.Context
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import com.example.simplenotes.domain.model.Note
import java.io.File
import java.io.OutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object CsvExporter {
    fun exportNotesToCsv(context: Context, notes: List<Note>): String? {
        val fileName = "SmartNotes_Export_${System.currentTimeMillis()}.csv"
        var outputStream: OutputStream? = null
        var filePath: String? = null

        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                // Android 10 (API 29) trở lên: Sử dụng MediaStore
                val resolver = context.contentResolver
                val contentValues = ContentValues().apply {
                    put(MediaStore.MediaColumns.DISPLAY_NAME, fileName)
                    put(MediaStore.MediaColumns.MIME_TYPE, "text/csv")
                    put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
                }
                
                val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues)
                if (uri != null) {
                    outputStream = resolver.openOutputStream(uri)
                    filePath = "Thư mục Downloads/$fileName"
                }
            } else {
                // Dưới Android 10: Ghi trực tiếp vào thư mục Downloads
                val downloadDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                if (!downloadDir.exists()) downloadDir.mkdirs()
                
                val file = File(downloadDir, fileName)
                outputStream = file.outputStream()
                filePath = file.absolutePath
            }

            outputStream?.use { stream ->
                // Viết BOM (Byte Order Mark) để Excel đọc tiếng Việt UTF-8 không bị lỗi font
                stream.write(byteArrayOf(0xEF.toByte(), 0xBB.toByte(), 0xBF.toByte()))
                
                // Viết Header của CSV
                val writer = stream.writer(Charsets.UTF_8)
                writer.append("ID,Tiêu Đề,Nội Dung,Ngày Tạo,Ngày Cập Nhật,Trạng Thái\n")
                
                val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault())

                notes.forEach { note ->
                    val id = note.id
                    val title = escapeCsv(note.title)
                    val content = escapeCsv(note.content)
                    val createdAt = dateFormat.format(Date(note.createdAt))
                    val updatedAt = dateFormat.format(Date(note.updatedAt))
                    val status = if (note.isDeleted) "Đã xóa (Thùng rác)" else "Đang kích hoạt"
                    
                    writer.append("$id,$title,$content,$createdAt,$updatedAt,$status\n")
                }
                writer.flush()
            }
            return filePath
        } catch (e: Exception) {
            e.printStackTrace()
            return null
        }
    }

    private fun escapeCsv(value: String): String {
        var escapedValue = value
        // Nếu chuỗi chứa dấu phẩy, dấu nháy kép hoặc dấu xuống dòng, ta phải bọc nó trong cặp dấu nháy kép ""
        if (escapedValue.contains(",") || escapedValue.contains("\"") || escapedValue.contains("\n")) {
            // Thay thế 1 dấu nháy kép bằng 2 dấu nháy kép (quy tắc của CSV)
            escapedValue = escapedValue.replace("\"", "\"\"")
            escapedValue = "\"$escapedValue\""
        }
        return escapedValue
    }
}