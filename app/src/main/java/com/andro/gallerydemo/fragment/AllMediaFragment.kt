package com.andro.gallerydemo.fragment

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import com.andro.gallerydemo.activity.MediaPreviewActivity
import com.andro.gallerydemo.adapter.MediaAdapter
import com.andro.gallerydemo.databinding.FragmentAllMediaBinding
import com.andro.gallerydemo.model.MediaModel
import com.andro.gallerydemo.other.MediaStoreManager
import com.andro.gallerydemo.other.PermissionUtils
import com.andro.gallerydemo.viewmodel.AllMediaViewModel


class AllMediaFragment : Fragment() {
    private val viewModel: AllMediaViewModel by viewModels()
    private val mediaList = mutableListOf<MediaModel>()
    private lateinit var binding: FragmentAllMediaBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentAllMediaBinding.inflate(inflater, container, false)

        setupRecyclerView()
        observeViewModel()

        if (PermissionUtils.hasPermissions(requireContext() as Activity)) {
            viewModel.loadAllMedia()
        } else {
            PermissionUtils.requestPermissions(requireActivity())
        }
        return binding.root
    }

    override fun onResume() {
        super.onResume()
        if (PermissionUtils.hasPermissions(requireContext() as Activity) && mediaList.isEmpty()) {
            viewModel.loadAllMedia()
        }
    }

    private fun setupRecyclerView() {
        binding.mediaRecyclerView.layoutManager = GridLayoutManager(requireContext(), 3)
        binding.mediaRecyclerView.adapter = MediaAdapter(requireContext(), mediaList) { position ->
            MediaStoreManager.mediaList = mediaList
            val intent = Intent(requireContext(), MediaPreviewActivity::class.java)
            intent.putExtra("position", position)
            startActivity(intent)
        }
    }

    private fun observeViewModel() {
        viewModel.mediaList.observe(viewLifecycleOwner) { list ->
            mediaList.clear()
            mediaList.addAll(list)
            binding.mediaRecyclerView.adapter?.notifyDataSetChanged()
        }
    }
}