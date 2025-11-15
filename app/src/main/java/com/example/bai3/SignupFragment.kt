package com.example.bai3 // Nhớ đổi thành tên package của bạn

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment

class SignupFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // "Thổi phồng" (Inflate) bản vẽ XML
        val view = inflater.inflate(R.layout.fragment_signup, container, false)

        // --- Ánh xạ View ---
        val btnSignupArrow: ImageView = view.findViewById(R.id.btn_signup_arrow)
        val tvForgot: TextView = view.findViewById(R.id.tv_forgot)

        // --- Cài "não" (Logic) ---
        btnSignupArrow.setOnClickListener {
            // TODO: Xử lý logic đăng ký tài khoản
            Toast.makeText(requireContext(), "Nút Đăng ký (mũi tên) được bấm", Toast.LENGTH_SHORT).show()
        }

        tvForgot.setOnClickListener {
            Toast.makeText(requireContext(), "Chuyển sang màn hình Quên mật khẩu...", Toast.LENGTH_SHORT).show()
        }

        return view
    }
}