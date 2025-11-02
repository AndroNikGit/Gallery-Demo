package com.andro.gallerydemo.viewmodel

import android.app.Application
import android.content.ContentUris
import android.provider.MediaStore
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.andro.gallerydemo.model.FolderModel

class FolderViewModel(application: Application) : AndroidViewModel(application) {

    private val _folderList = MutableLiveData<List<FolderModel>>()
    val folderList: LiveData<List<FolderModel>> = _folderList

    fun loadFolders() {
        val context = getApplication<Application>()

        val folderItems = mutableListOf<FolderModel>()
        val folderMap = linkedMapOf<String, MutableList<Long>>()   // bucketId → ids
        val bucketNameMap = hashMapOf<String, String>()            // bucketId → name

        val projection = arrayOf(
            MediaStore.Files.FileColumns._ID,
            MediaStore.Files.FileColumns.BUCKET_DISPLAY_NAME,
            MediaStore.Files.FileColumns.BUCKET_ID
        )

        val cursor = context.contentResolver.query(
            MediaStore.Files.getContentUri("external"),
            projection, null, null,
            MediaStore.Files.FileColumns.DATE_ADDED + " DESC"
        )

        cursor?.use {
            val idCol = it.getColumnIndexOrThrow(MediaStore.Files.FileColumns._ID)
            val bucketNameCol = it.getColumnIndexOrThrow(MediaStore.Files.FileColumns.BUCKET_DISPLAY_NAME)
            val bucketIdCol = it.getColumnIndexOrThrow(MediaStore.Files.FileColumns.BUCKET_ID)

            while (it.moveToNext()) {
                val id = it.getLong(idCol)
                val bucketName = it.getString(bucketNameCol) ?: "Unknown"
                val bucketId = it.getString(bucketIdCol)

                bucketNameMap[bucketId] = bucketName
                folderMap.getOrPut(bucketId) { mutableListOf() }.add(id)
            }
        }

        folderMap.forEach { (bucketId, ids) ->
            val firstId = ids.first()
            val uri = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, firstId)

            folderItems.add(
                FolderModel(
                    folderName = bucketNameMap[bucketId] ?: "Unknown",
                    bucketId = bucketId,
                    firstFileUri = uri.toString(),
                    mediaCount = ids.size
                )
            )
        }

        _folderList.postValue(folderItems)
    }
}