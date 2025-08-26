package mateusz.krawczynski.easyweb

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import mateusz.krawczynski.easyweb.databinding.ActivityWebacBinding

class webac : AppCompatActivity() {
    lateinit var binding: ActivityWebacBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWebacBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val myWebView: WebView = binding.web
        myWebView.settings.javaScriptEnabled = true
        myWebView.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView, url: String): Boolean {
                return false
            }
        }
        val url = intent.getStringExtra("url").toString()

        myWebView.loadUrl(url)
    }
}