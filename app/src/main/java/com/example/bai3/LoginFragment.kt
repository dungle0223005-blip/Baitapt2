package com.example.bai3 // Nhớ đổi thành tên package của bạn

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
import androidx.fragment.app.Fragment

class LoginFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // "Thổi phồng" (Inflate) bản vẽ XML
        val view = inflater.inflate(R.layout.fragment_login, container, false)

        // --- Ánh xạ các View từ "view" vừa thổi ---
        val btnLoginArrow: ImageView = view.findViewById(R.id.btn_login_arrow)
        val btnFacebook: AppCompatButton = view.findViewById(R.id.btn_facebook)
        val btnGoogle: AppCompatButton = view.findViewById(R.id.btn_google)
        val tvRegister: TextView = view.findViewById(R.id.tv_register)

        // --- Cài "não" (Logic) cho các nút ---

        btnLoginArrow.setOnClickListener {
            // TODO: Xử lý logic đăng nhập
            // (Ví dụ: Chuyển sang màn hình ProfileFragment sau khi login thành công)
            Toast.makeText(requireContext(), "Nút Login (mũi tên) được bấm", Toast.LENGTH_SHORT).show()
        }

        btnFacebook.setOnClickListener {
            Toast.makeText(requireContext(), "Đăng nhập Facebook...", Toast.LENGTH_SHORT).show()
        }

        btnGoogle.setOnClickListener {
            Toast.makeText(requireContext(), "Đăng nhập Google...", Toast.LENGTH_SHORT).show()
        }

        tvRegister.setOnClickListener {
            // TODO: Báo cho MainActivity biết để chuyển sang SignupFragment
            Toast.makeText(requireContext(), "Chuyển sang màn hình Đăng ký...", Toast.LENGTH_SHORT).show()
        }

        return view // Trả về "cái xác" đã được "thổi hồn"
    }
}