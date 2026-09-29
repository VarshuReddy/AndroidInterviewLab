package com.project.android_fundamentals.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

/**
 * goAsync()?
 *
 * Sometimes you need a little asynchronous work after receiving the broadcast.
 *
 * You can use:
 *
 * val pendingResult = goAsync()
 *
 * CoroutineScope(Dispatchers.IO).launch {
 *
 *     // short async work
 *
 *     pendingResult.finish()
 * }
 *
 * The important concept:
 *
 * goAsync()
 *    ↓
 * temporarily keeps receiver processing alive
 *    ↓
 * finish()
 *
 * But goAsync() does NOT turn BroadcastReceiver into a long-running background component.
 */
class MyReceiver: BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        Log.d(
            "MyReceiver",
            "Received: ${intent?.action}"
        )
    }
}