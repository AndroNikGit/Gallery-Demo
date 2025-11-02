package com.andro.gallerydemo.viewmodel

import android.app.Application
import android.content.ContentUris
import android.provider.MediaStore
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.andro.gallerydemo.model.MediaModel

class FolderMediaViewModel(application: Application) : AndroidViewModel(application) {

    private val _mediaList = MutableLiveData<List<MediaModel>>()
    val mediaList: LiveData<List<MediaModel>> = _mediaList

    fun loadMedia(bucketId: String) {
        val context = getApplication<Application>()
        val list = mutableListOf<MediaModel>()

        val projection = arrayOf(
            MediaStore.Files.FileColumns._ID,
            MediaStore.Files.FileColumns.MEDIA_TYPE
        )

        val selection = "${MediaStore.Files.FileColumns.BUCKET_ID}=?"
        val selectionArgs = arrayOf(bucketId)

        val cursor = context.contentResolver.query(
            MediaStore.Files.getContentUri("external"),
            projection,
            selection,
            selectionArgs,
            MediaStore.Files.FileColumns.DATE_ADDED + " DESC"
        )

        cursor?.use {
            val idCol = it.getColumnIndexOrThrow(MediaStore.Files.FileColumns._ID)
            val typeCol = it.getColumnIndexOrThrow(MediaStore.Files.FileColumns.MEDIA_TYPE)

            while (it.moveToNext()) {
                val id = it.getLong(idCol)
                val type = it.getInt(typeCol)
                val isVideo = type == MediaStore.Files.FileColumns.MEDIA_TYPE_VIDEO

                val uri = if (isVideo)
                    ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, id)
                else
                    ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, id)

                list.add(MediaModel(uri.toString(), isVideo))
            }
        }

        _mediaList.postValue(list)
    }
}