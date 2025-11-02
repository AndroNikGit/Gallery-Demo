package com.andro.gallerydemo.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.andro.gallerydemo.model.FolderModel
import com.andro.gallerydemo.databinding.ItemFolderBinding
import com.bumptech.glide.Glide

class FolderAdapter(
    private val context: Context,
    private val folderList: List<FolderModel>,
    private val onFolderClick: (FolderModel) -> Unit
) : RecyclerView.Adapter<FolderAdapter.FolderViewHolder>() {

    inner class FolderViewHolder(val binding: ItemFolderBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FolderViewHolder {
        val binding = ItemFolderBinding.inflate(LayoutInflater.from(context), parent, false)
        return FolderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FolderViewHolder, position: Int) {
        val folder = folderList[position]

        holder.binding.folderName.text = folder.folderName
        holder.binding.folderCount.text = "${folder.mediaCount}"

        Glide.with(context)
            .load(folder.firstFileUri)
            .centerCrop()
            .into(holder.binding.folderImage)

        holder.itemView.setOnClickListener {
            onFolderClick(folder)
        }
    }

    override fun getItemCount() = folderList.size
}
