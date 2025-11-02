package com.andro.gallerydemo.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.andro.gallerydemo.adapter.PreviewPagerAdapter
import com.andro.gallerydemo.databinding.ActivityMediaPreviewBinding
import com.andro.gallerydemo.other.MediaStoreManager

class MediaPreviewActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMediaPreviewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMediaPreviewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val mediaList = MediaStoreManager.mediaList
        val startPosition = intent.getIntExtra("position", 0)

        val adapter = PreviewPagerAdapter(this, mediaList)
        binding.viewPager.adapter = adapter
        binding.viewPager.setCurrentItem(startPosition, false)

        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                adapter.notifyDataSetChanged()
            }
        })

    }
}