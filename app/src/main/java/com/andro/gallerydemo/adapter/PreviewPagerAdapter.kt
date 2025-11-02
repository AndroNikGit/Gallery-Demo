package com.andro.gallerydemo.adapter

import android.content.Context
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.VideoView
import androidx.recyclerview.widget.RecyclerView
import com.andro.gallerydemo.model.MediaModel
import com.andro.gallerydemo.R
import com.bumptech.glide.Glide

class PreviewPagerAdapter(
    val context: Context,
    private val mediaList: List<MediaModel>
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val TYPE_IMAGE = 1
    private val TYPE_VIDEO = 2

    override fun getItemViewType(position: Int): Int {
        return if (mediaList[position].isVideo) TYPE_VIDEO else TYPE_IMAGE
    }

    override fun getItemCount() = mediaList.size

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == TYPE_VIDEO) {
            val view = LayoutInflater.from(context)
                .inflate(R.layout.item_preview_video, parent, false)
            VideoViewHolder(view)
        } else {
            val view = LayoutInflater.from(context)
                .inflate(R.layout.item_preview_image, parent, false)
            ImageViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val media = mediaList[position]

        if (holder is ImageViewHolder) {
            Glide.with(context)
                .load(media.uri)
                .into(holder.image)
        } else if (holder is VideoViewHolder) {
            holder.videoView.stopPlayback()
            holder.videoView.setVideoURI(Uri.parse(media.uri))
            holder.videoView.setOnPreparedListener { mp ->
                mp.isLooping = true
                holder.videoView.start()
            }
        }
    }

    inner class ImageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.ivPreview)
    }

    inner class VideoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val videoView: VideoView = itemView.findViewById(R.id.vvPreview)
    }
}

