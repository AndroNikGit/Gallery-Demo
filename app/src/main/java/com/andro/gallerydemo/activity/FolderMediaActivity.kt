package com.andro.gallerydemo.activity

import android.content.ContentUris
import android.content.Intent
import android.os.Bundle
import android.provider.MediaStore
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.andro.gallerydemo.R
import com.andro.gallerydemo.adapter.MediaAdapter
import com.andro.gallerydemo.databinding.ActivityFolderMediaBinding
import com.andro.gallerydemo.model.MediaModel
import com.andro.gallerydemo.other.MediaStoreManager
import com.andro.gallerydemo.viewmodel.FolderMediaViewModel

class FolderMediaActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFolderMediaBinding
    private val viewModel: FolderMediaViewModel by viewModels()
    private val mediaList = mutableListOf<MediaModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFolderMediaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val bucketId = intent.getStringExtra("bucketId")!!
        val folderName = intent.getStringExtra("folderName")

        binding.tvFolderName.text = folderName
        setupRecyclerView()
        observeViewModel()

        viewModel.loadMedia(bucketId)
    }

    private fun setupRecyclerView() {
        binding.folderMediaRecyclerView.layoutManager = GridLayoutManager(this, 3)
        binding.folderMediaRecyclerView.adapter = MediaAdapter(this, mediaList) { pos ->
            MediaStoreManager.mediaList = mediaList
            val i = Intent(this, MediaPreviewActivity::class.java)
            i.putExtra("position", pos)
            startActivity(i)
        }
    }

    private fun observeViewModel() {
        viewModel.mediaList.observe(this) { list ->
            mediaList.clear()
            mediaList.addAll(list)
            binding.folderMediaRecyclerView.adapter?.notifyDataSetChanged()
        }
    }
}