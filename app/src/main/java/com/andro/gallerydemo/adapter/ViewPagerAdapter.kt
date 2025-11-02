package com.andro.gallerydemo.adapter

import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.andro.gallerydemo.fragment.AllMediaFragment
import com.andro.gallerydemo.fragment.FolderFragment

class ViewPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount() = 2
    override fun createFragment(position: Int) =
        if (position == 0) AllMediaFragment() else FolderFragment()
}
