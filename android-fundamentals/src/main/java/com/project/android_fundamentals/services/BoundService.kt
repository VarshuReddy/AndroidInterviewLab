package com.project.android_fundamentals.services

import android.app.Service
import android.content.Intent
import android.os.Binder
import android.os.IBinder

/**
 *Activity
 *    ↓ bindService()
 * Service
 *    ↓
 * Binder
 *    ↓
 * Activity gets Service reference
 *
 * he Activity can do something like:
 *
 * service.getMessage()
 *
 * | Started Service                        | Bound Service               |
 * | -------------------------------------- | --------------------------- |
 * | `startService()`                       | `bindService()`             |
 * | Runs independently of caller lifecycle | Exists for bound clients    |
 * | `onStartCommand()`                     | `onBind()`                  |
 * | `stopService()` / `stopSelf()`         | `unbindService()`           |
 * | Caller doesn't need to stay connected  | Client maintains connection |
 * | Good for ongoing work                  | Good for communication      |
 *
 */
class BoundService: Service() {

    private  val binder = LocalBinder()


    inner class LocalBinder : Binder(){
        fun getService(): BoundService{
            return this@BoundService
        }
    }

    override fun onBind(p0: Intent?): IBinder {
        return binder
    }

    fun getMessage(): String {
        return "Hello from Bound Service"
    }

    override fun onUnbind(intent: Intent?): Boolean {
        return super.onUnbind(intent)
    }

    override fun onDestroy() {
        super.onDestroy()
    }

}