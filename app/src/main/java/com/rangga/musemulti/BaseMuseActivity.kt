package com.rangga.musemulti

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

open class BaseMuseActivity(private val accountNumber: Int) : AppCompatActivity() {
    private lateinit var webView: WebView
    private val MUSE_URL = "https://muse.ai"

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            try { WebView.setDataDirectorySuffix("akun_$accountNumber") } catch (_: Exception) {}
        }
        setContentView(R.layout.activity_main)
        webView = findViewById(R.id.webView)
        webView.webViewClient = WebViewClient()
        webView.webChromeClient = WebChromeClient()
        webView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            databaseEnabled = true
            cacheMode = WebSettings.LOAD_DEFAULT
            userAgentString = userAgentString.replace("; wv", "")
        }
        webView.loadUrl(MUSE_URL)
        setupNavigation()
    }

    private fun setupNavigation() {
        val mapping = listOf(
            R.id.btnAcc1 to Pair(1, MainActivity::class.java),
            R.id.btnAcc2 to Pair(2, Account2Activity::class.java),
            R.id.btnAcc3 to Pair(3, Account3Activity::class.java),
            R.id.btnAcc4 to Pair(4, Account4Activity::class.java),
            R.id.btnAcc5 to Pair(5, Account5Activity::class.java),
            R.id.btnAcc6 to Pair(6, Account6Activity::class.java)
        )
        for ((btnId, info) in mapping) {
            val (num, targetClass) = info
            val btn = findViewById<Button>(btnId)
            if (num == accountNumber) {
                btn.setBackgroundColor(Color.parseColor("#2563EB"))
                btn.setTextColor(Color.WHITE)
            } else {
                btn.setBackgroundColor(Color.parseColor("#1E293B"))
                btn.setTextColor(Color.parseColor("#CBD5E1"))
                btn.setOnClickListener {
                    val intent = Intent(this, targetClass).apply { addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT) }
                    startActivity(intent)
                    overridePendingTransition(0, 0)
                }
            }
        }
        findViewById<Button>(R.id.btnReload).setOnClickListener { webView.reload() }
    }

    override fun onBackPressed() {
        if (webView.canGoBack()) webView.goBack() else super.onBackPressed()
    }
}
