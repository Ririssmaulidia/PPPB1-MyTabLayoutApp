package com.example.mytablayoutapp

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import com.example.mytablayoutapp.R
import androidx.fragment.app.Fragment
import com.example.mytablayoutapp.MainActivity

class RegisterFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_register, container, false)

        val txtLogin = view.findViewById<TextView>(R.id.txt_login)
        txtLogin.setOnClickListener {
            (requireActivity() as MainActivity).navigateToTab(0) // 0 = tab Login
        }

        val btnRegister = view.findViewById<Button>(R.id.btn_register)
        btnRegister.setOnClickListener {
            val intent = Intent(requireContext(), WelcomeActivity::class.java)
            startActivity(intent)
        }

        return view
    }
}

private fun MainActivity.navigateToTab(i: Int) {}