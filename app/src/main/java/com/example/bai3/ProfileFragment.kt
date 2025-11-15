package com.example.bai3 // Nhớ đổi thành tên package của bạn

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment

class ProfileFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Nhiệm vụ duy nhất: "Thổi phồng" cái layout profile lên
        // (Sau này cần logic bấm 8 nút icon thì sẽ code thêm ở đây)
        val view = inflater.inflate(R.layout.fragment_profile, container, false)

        // TODO: Ánh xạ 8 nút icon và cài logic...

        return view
    }
}