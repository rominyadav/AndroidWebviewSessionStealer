package com.demo.vulnerableapp;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import android.util.Log;

public class MainActivity extends Activity {
    private WebView webView;
    private String userToken = "user_session_12345";
    private String sensitiveData = "credit_card:4532-1234-5678-9012";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        webView = findViewById(R.id.webview);
        setupVulnerableWebView();
        
        // Load the "trusted" website
        webView.loadUrl("file:///android_asset/index.html");
    }

    private void setupVulnerableWebView() {
        // VULNERABILITY 1: JavaScript enabled without proper validation
        webView.getSettings().setJavaScriptEnabled(true);
        
        // VULNERABILITY 2: File access enabled
        webView.getSettings().setAllowFileAccess(true);
        webView.getSettings().setAllowFileAccessFromFileURLs(true);
        
        // VULNERABILITY 3: Dangerous JavaScript interface
        webView.addJavascriptInterface(new VulnerableJSInterface(), "Android");
        
        // VULNERABILITY 4: No certificate validation
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedSslError(android.webkit.WebView view, 
                    android.webkit.SslErrorHandler handler, 
                    android.net.http.SslError error) {
                handler.proceed(); // Accept all SSL certificates
            }
        });
    }

    public class VulnerableJSInterface {
        @JavascriptInterface
        public String getSessionToken() {
            return userToken;
        }
        
        @JavascriptInterface
        public String getSensitiveData() {
            return sensitiveData;
        }
        
        @JavascriptInterface
        public void sendDataToServer(String data) {
            Log.d("STOLEN_DATA", "Data sent: " + data);
            // In real attack, this would send to attacker's server
        }
        
        @JavascriptInterface
        public void showToast(String message) {
            Toast.makeText(MainActivity.this, message, Toast.LENGTH_LONG).show();
        }
    }
}