package com.adam.ailancher

import android.accessibilityservice.AccessibilityService
import android.os.Handler
import android.os.Looper
import android.view.accessibility.AccessibilityEvent

class AutoReturnAccessibilityService : AccessibilityService() {

    companion object {
        var shouldReturnHome = false
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (!shouldReturnHome) return

        if (event?.packageName == "com.openai.chatgpt") {
            shouldReturnHome = false
            Handler(Looper.getMainLooper()).postDelayed({
                performGlobalAction(GLOBAL_ACTION_HOME)
            }, 2500)
        }
    }

    override fun onInterrupt() {}
}