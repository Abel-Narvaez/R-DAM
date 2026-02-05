package com.example.exament1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.exament1.databinding.ActivityIdentityBinding


class Activity_Identity : AppCompatActivity() {
    private lateinit var binding: ActivityIdentityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityIdentityBinding.inflate(layoutInflater)

        setContentView(binding.root)
        binding.BackBtn.setOnClickListener {
            finish()
        }

    }
}