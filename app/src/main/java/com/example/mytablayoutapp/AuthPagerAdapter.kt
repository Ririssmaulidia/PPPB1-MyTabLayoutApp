package com.example.mytablayoutapp

import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class AuthPagerAdapter(activity: AppCompatActivity) :
    FragmentStateAdapter(activity) {

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> LoginFragment()   // Tab pertama = Login
            1 -> RegisterFragment()            // Tab kedua = Register
            else -> Fragment()
        }
    }


    override fun getItemCount(): Int {
        return 2
    }
}