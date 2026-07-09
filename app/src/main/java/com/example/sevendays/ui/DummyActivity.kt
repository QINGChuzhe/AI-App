package com.example.sevendays.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.sevendays.databinding.ActivityDummyBinding

class DummyActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDummyBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDummyBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.tvTitle.text = intent.getStringExtra("title") ?: "占位"
    }
}
