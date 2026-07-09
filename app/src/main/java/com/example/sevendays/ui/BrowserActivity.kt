package com.example.sevendays.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.sevendays.databinding.ActivityBrowserBinding

class BrowserActivity : AppCompatActivity() {
    companion object { const val EXTRA_URL = "extra_url" }
    private lateinit var binding: ActivityBrowserBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBrowserBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val url = intent.getStringExtra(EXTRA_URL) ?: ""
        binding.webview.webViewClient = android.webkit.WebViewClient()
        binding.webview.webChromeClient = android.webkit.WebChromeClient()
        binding.webview.settings.javaScriptEnabled = true
        binding.webview.loadUrl(url)
    }
}
