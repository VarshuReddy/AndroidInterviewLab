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