// Nhớ đổi tên package cho khớp với project của bạn (ví dụ: com.example.bai3)
package com.example.bai3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {

    // Khai báo 3 "vũ khí"
    private lateinit var viewPager: ViewPager2
    private lateinit var tabLayout: TabLayout
    private lateinit var adapter: ScreenAdapter // (Hoặc ViewPagerAdapter, tùy bạn đặt tên)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // Dùng cái layout "vỏ" (ở trên)

        // 1. Ánh xạ (Nắm lấy)
        viewPager = findViewById(R.id.view_pager)
        tabLayout = findViewById(R.id.tab_layout)

        // 2. Khởi tạo "Bộ tiếp đạn" (Adapter)
        // (Tôi thấy bạn có file ScreenAdapter.kt, nên tôi dùng nó)
        adapter = ScreenAdapter(this)
        viewPager.adapter = adapter

        // 3. Nối "xịn" (TabLayoutMediator)
        // Đây là "phép thuật" nối Tab với ViewPager
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            // Gán tên cho 3 cái tab
            tab.text = when (position) {
                0 -> "Login"
                1 -> "Signup"
                2 -> "Profile"
                else -> ""
            }
        }.attach()
    }
}