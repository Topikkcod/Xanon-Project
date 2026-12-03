package com.xanon.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.WindowManager
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import java.net.HttpURLConnection
import java.net.URL
import kotlin.concurrent.thread

class MainActivity : Activity() {
    private lateinit var web: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(8, 7, 14)
        window.navigationBarColor = Color.rgb(8, 7, 14)
        window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE)

        web = WebView(this)
        web.setBackgroundColor(Color.rgb(8, 7, 14))
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.webChromeClient = WebChromeClient()
        web.webViewClient = WebViewClient()
        
        web.addJavascriptInterface(WebAppInterface(), "Android")
        web.loadUrl("file:///android_asset/index.html")
        setContentView(web)
    }

    inner class WebAppInterface {
        @JavascriptInterface
        fun requestPairing(phone: String, callbackId: String) {
            thread {
                try {
                    // GANTI 127.0.0.1 JADI IP VPS LU KALAU SERVER NYA DI LUAR
                    val url = URL("http://127.0.0.1:3000/generate-code?phone=$phone")
                    val conn = url.openConnection() as HttpURLConnection
                    val response = conn.inputStream.bufferedReader().readText()
                    runOnUiThread {
                        web.evaluateJavascript("onPairingResponse('$callbackId', '$response')", null)
                    }
                } catch (e: Exception) {
                    runOnUiThread {
                        web.evaluateJavascript("onPairingResponse('$callbackId', '{\"success\":false, \"error\":\"Server API Mati\"}')", null)
                    }
                }
            }
        }

        @JavascriptInterface
        fun sendBug(phone: String, amount: String, callbackId: String) {
            thread {
                try {
                    val url = URL("http://127.0.0.1:3000/send-bug?phone=$phone&amount=$amount")
                    val conn = url.openConnection() as HttpURLConnection
                    val response = conn.inputStream.bufferedReader().readText()
                    runOnUiThread {
                        web.evaluateJavascript("onBugResponse('$callbackId', '$response')", null)
                    }
                } catch (e: Exception) {
                    runOnUiThread {
                        web.evaluateJavascript("onBugResponse('$callbackId', '{\"success\":false, \"error\":\"Server API Mati\"}')", null)
                    }
                }
            }
        }
    }
}
