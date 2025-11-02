package com.andro.gallerydemo.fragment

import android.content.ContentUris
import android.content.Intent
import android.os.Bundle
import android.provider.MediaStore
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import com.andro.gallerydemo.activity.FolderMediaActivity
import com.andro.gallerydemo.adapter.FolderAdapter
import com.andro.gallerydemo.model.FolderModel
import com.andro.gallerydemo.databinding.FragmentFolderBinding
import com.andro.gallerydemo.viewmodel.FolderViewModel

class FolderFragment : Fragment() {
    private val folderList = mutableListOf<FolderModel>()
    private val viewModel: FolderViewModel by viewModels()
    private lateinit var binding: FragmentFolderBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentFolderBinding.inflate(inflater, container, false)
        setupRecyclerView()
        observeViewModel()
        viewModel.loadFolders()
        return binding.root
    }

    private fun setupRecyclerView() {
        binding.mediaRecyclerView.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.mediaRecyclerView.adapter = FolderAdapter(requireContext(), folderList) { folder ->
            val intent = Intent(requireContext(), FolderMediaActivity::class.java)
            intent.putExtra("bucketId", folder.bucketId)
            intent.putExtra("folderName", folder.folderName)
            startActivity(intent)
        }
    }

    private fun observeViewModel() {
        viewModel.folderList.observe(viewLifecycleOwner) { list ->
            folderList.clear()
            folderList.addAll(list)
            binding.mediaRecyclerView.adapter?.notifyDataSetChanged()
        }
    }
}