package com.andro.gallerydemo.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.andro.gallerydemo.model.MediaModel
import com.andro.gallerydemo.databinding.ItemMediaBinding
import com.bumptech.glide.Glide

class MediaAdapter(
    private val context: Context,
    private val mediaList: List<MediaModel>,
    private val onItemClick: (position: Int) -> Unit
) : RecyclerView.Adapter<MediaAdapter.MediaViewHolder>() {

    inner class MediaViewHolder(val binding: ItemMediaBinding) :
        RecyclerView.ViewHolder(binding.root) {
        init {
            binding.root.setOnClickListener {
                onItemClick(adapterPosition)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MediaViewHolder {
        val binding = ItemMediaBinding.inflate(LayoutInflater.from(context), parent, false)
        return MediaViewHolder(binding)
    }

    override fun getItemCount() = mediaList.size

    override fun onBindViewHolder(holder: MediaViewHolder, position: Int) {
        val item = mediaList[position]
        Glide.with(context)
            .load(item.uri)
            .centerCrop()
            .into(holder.binding.thumbImage)
        holder.binding.videoIcon.visibility =
            if (item.isVideo) android.view.View.VISIBLE else android.view.View.GONE
    }
}
