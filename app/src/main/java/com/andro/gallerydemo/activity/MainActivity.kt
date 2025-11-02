package com.andro.gallerydemo.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.andro.gallerydemo.adapter.ViewPagerAdapter
import com.andro.gallerydemo.databinding.ActivityMainBinding
import com.andro.gallerydemo.other.PermissionUtils
import com.andro.gallerydemo.viewmodel.MainViewModel
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupViewPager()
        handlePermissions()
        observeViewModel()
    }

    private fun setupViewPager() {
        val adapter = ViewPagerAdapter(this)
        binding.viewPager.adapter = adapter

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, pos ->
            tab.text = if (pos == 0) "Photos" else "Albums"
        }.attach()
    }

    private fun handlePermissions() {
        if (!PermissionUtils.hasPermissions(this)) {
            PermissionUtils.requestPermissions(this)
        } else {
            viewModel.updatePermissionStatus(true)
        }
    }

    private fun observeViewModel() {
        viewModel.permissionStatus.observe(this, Observer { granted ->
            if (granted) {
                // Later: Trigger load images/albums
            }
        })
    }
}