# WebView Session Stealing Demo Script

## Presentation Flow for CEH

### 1. Introduction (2 minutes)
- "Today I'll demonstrate how malicious apps can steal user sessions through WebView vulnerabilities"
- Show statistics: "73% of Android apps use WebView components"

### 2. Vulnerability Overview (3 minutes)
**Show the vulnerable code in MainActivity.java:**
```java
// Point out these dangerous configurations:
webView.getSettings().setJavaScriptEnabled(true);
webView.getSettings().setAllowFileAccess(true);
webView.addJavascriptInterface(new VulnerableJSInterface(), "Android");
```

**Explain the risks:**
- JavaScript interface exposes app functions to web content
- File access allows reading local files
- No SSL certificate validation
- Shared session storage

### 3. Live Demo (5 minutes)

**Step 1: Show the "legitimate" banking app**
- Open the Android app
- Point out it looks like a normal banking portal

**Step 2: Demonstrate the attack**
- User enters credentials
- Show how JavaScript immediately steals:
  - Session tokens via `Android.getSessionToken()`
  - Sensitive data via `Android.getSensitiveData()`
  - Form inputs in real-time
  - Cookies and localStorage

**Step 3: Show the stolen data**
- Display the JSON output showing all captured information
- Explain how this data would be sent to attacker's server

### 4. Attack Vectors Explained (3 minutes)

**Vector 1: JavaScript Interface Abuse**
```javascript
// Malicious JavaScript can call:
Android.getSessionToken();
Android.getSensitiveData();
Android.sendDataToServer(stolenData);
```

**Vector 2: File System Access**
```javascript
// Can read sensitive files:
fetch('file:///system/etc/hosts')
fetch('file:///data/data/com.app/databases/user.db')
```

**Vector 3: Session Hijacking**
- Cookies shared between WebView and app
- No isolation between web content and app data

### 5. Mitigation Strategies (2 minutes)

**Secure WebView Configuration:**
```java
// Disable dangerous features
webView.getSettings().setAllowFileAccess(false);
webView.getSettings().setAllowFileAccessFromFileURLs(false);

// Validate SSL certificates
webView.setWebViewClient(new WebViewClient() {
    @Override
    public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
        handler.cancel(); // Reject invalid certificates
    }
});

// Avoid JavaScript interfaces or use @JavascriptInterface carefully
// Implement proper input validation
```

### 6. Key Takeaways
- Always validate WebView configurations
- Minimize JavaScript interface exposure
- Implement proper certificate validation
- Use separate cookie stores for WebView
- Regular security audits of mobile apps

## Demo Tips
- Have the Android emulator ready with the app installed
- Use a large screen/projector for code visibility
- Emphasize the "legitimate" appearance of the malicious site
- Show the real-time data theft as user types
- Highlight how easy it is to exploit these vulnerabilities