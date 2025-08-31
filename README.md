# WebView Session Stealing Demo - CEH Presentation

## Overview
This demo demonstrates common WebView vulnerabilities in Android applications that can lead to session stealing and data theft.

## Vulnerabilities Demonstrated

### 1. JavaScript Interface Exposure
- `addJavascriptInterface()` with dangerous methods
- Direct access to app functions from web content

### 2. Insecure WebView Configuration
- `setAllowFileAccess(true)` - File system access
- `setJavaScriptEnabled(true)` without proper validation
- Missing certificate validation

### 3. Session Storage Sharing
- Cookies shared between WebView and app
- Session tokens accessible via JavaScript

## Project Structure
```
├── VulnerableApp/          # Android app with WebView vulnerabilities
├── MaliciousWebsite/       # Web content that exploits the vulnerabilities
└── README.md              # This file
```

## Demo Flow
1. User opens the vulnerable Android app
2. App loads a "trusted" website in WebView
3. Malicious JavaScript executes and steals session data
4. Stolen data is exfiltrated to attacker's server

## Educational Purpose
This demo is for educational purposes only to demonstrate security vulnerabilities in mobile applications.