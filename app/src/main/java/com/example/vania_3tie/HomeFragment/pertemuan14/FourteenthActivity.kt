package com.example.vania_3tie.HomeFragment.pertemuan14

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.vania_3tie.databinding.ActivityFourteenthBinding
import com.google.android.material.tabs.TabLayoutMediator

class FourteenthActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFourteenthBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFourteenthBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup Toolbar & tombol back
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Setup ViewPager2 & TabLayout
        val adapter = FourteenthTabsAdapter(this)
        binding.viewPager.adapter = adapter

        val tabTitles = arrayOf("Capture", "Generate QR", "Scan QR")
        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = tabTitles[position]
        }.attach()
    }
}