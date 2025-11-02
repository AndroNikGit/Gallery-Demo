package com.andro.gallerydemo.other


import android.content.Context
import android.net.Uri
import android.provider.MediaStore
import java.io.File

object FileUtils {

    private const val PREF_NAME = "hidden_media_prefs"
    private const val KEY_HIDDEN_LIST = "hidden_list"
    private const val TAG = "FileUtils"

    fun getFileFromUri(context: Context, uri: Uri): File? {
        return try {
            val pathColumn = arrayOf(MediaStore.MediaColumns.DATA)
            val cursor = context.contentResolver.query(uri, pathColumn, null, null, null)
            cursor?.use {
                val columnIndex = it.getColumnIndexOrThrow(MediaStore.MediaColumns.DATA)
                if (it.moveToFirst()) return File(it.getString(columnIndex))
            }
            null
        } catch (e: Exception) {
            null
        }
    }

}

