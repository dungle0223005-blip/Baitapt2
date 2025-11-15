// Nhớ đổi tên package cho khớp (ví dụ: com.example.bai3)
package com.example.bai3

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class ScreenAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity) {

    // 1. Báo cáo: "Tôi có 3 màn hình"
    override fun getItemCount(): Int {
        return 3
    }

    // 2. Báo cáo: "Vị trí X là màn hình Y"
    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> LoginFragment()     // Vị trí 0: Màn hình Login
            1 -> SignupFragment()    // Vị trí 1: Màn hình Signup
            2 -> ProfileFragment()   // Vị trí 2: Màn hình Profile
            else -> LoginFragment()  // Mặc định (phòng hờ)
        }
    }
}