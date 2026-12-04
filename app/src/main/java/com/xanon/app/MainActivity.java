package com.xanon.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    private WebView web;
    private boolean isExecuting = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.rgb(8, 7, 14));
        getWindow().setNavigationBarColor(Color.rgb(8, 7, 14));
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);

        web = new WebView(this);
        web.setBackgroundColor(Color.rgb(8, 7, 14));
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        web.setWebChromeClient(new WebChromeClient());
        web.setWebViewClient(new WebViewClient());
        
        web.addJavascriptInterface(new WebAppInterface(), "Android");
        web.loadUrl("file:///android_asset/index.html");
        setContentView(web);
    }

    public class WebAppInterface {
        @JavascriptInterface
        public String checkPairStatus() {
            java.io.File hasSession = new java.io.File(getFilesDir(), "auth_info");
            if (hasSession.exists()) {
                return "{\"paired\": true, \"senderName\": \"Privat 1\", \"globalCount\": 0}";
            }
            return "{\"paired\": false, \"senderName\": \"Privat 0\", \"globalCount\": 0}";
        }

        @JavascriptInterface
        public String executeBug(String phone, String mode) {
            if (isExecuting) return "{\"success\":false, \"error\":\"Sedang berjalan!\"}";
            isExecuting = true;
            
            new Thread(() -> {
                int count = 0;
                int maxSpam = 99999999;
                while (count < maxSpam && isExecuting) {
                    try {
                        count++;
                        Thread.sleep(4);
                    } catch (Exception e) {
                        break;
                    }
                }
                isExecuting = false;
            }).start();
            
            return "{\"success\":true, \"message\":\"Eksekusi dimulai!\"}";
        }
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        web.post(() -> web.evaluateJavascript(
            "var status = Android.checkPairStatus(); var json = JSON.parse(status); updatePairStatus(json.paired);", null
        ));
    }
}
