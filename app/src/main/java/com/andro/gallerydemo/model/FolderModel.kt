package com.andro.gallerydemo.model

data class FolderModel(
    val folderName: String,
    val bucketId: String,
    val firstFileUri: String, 
    val mediaCount: Int
)
