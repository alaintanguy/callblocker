package com.example.callblocker

import android.telecom.Call
import android.telecom.CallScreeningService
import android.os.Handler
import android.util.Log
import android.widget.Toast

class MyCallScreeningService : CallScreeningService() {
    override fun onScreenCall(callDetails: Call.Details) {
        val number = callDetails.handle?.schemeSpecificPart ?: ""
        val prefs = getSharedPreferences("blacklist", MODE_PRIVATE)
        val patterns = prefs.getStringSet("numbers", emptySet()) ?: emptySet()

        val shouldBlock = patterns.any { matchesPattern(number, it) }

        if (shouldBlock) {
            val response = CallResponse.Builder()
                .setDisallowCall(true)
                .setRejectCall(true)
                .setSkipCallLog(false)
                .setSkipNotification(true)
                .build()
            respondToCall(callDetails, response)
            Log.d("CallBlocker", "Rejected call from: $number")
            Handler(mainLooper).post {
                Toast.makeText(applicationContext, "Rejected: $number", Toast.LENGTH_LONG).show()
            }
        } else {
            respondToCall(callDetails, CallResponse.Builder().build())
        }
    }

    private fun matchesPattern(number: String, pattern: String): Boolean {
        val escaped = Regex.escape(pattern).replace("\*", "*")
        val regexPattern = "^" + escaped.replace("*", "[0-9]") + "\$"
        return Regex(regexPattern).matches(number)
    }
}
