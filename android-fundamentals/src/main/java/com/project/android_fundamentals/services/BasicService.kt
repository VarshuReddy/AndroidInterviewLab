package com.project.android_fundamentals.services

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log
import kotlin.time.Duration.Companion.milliseconds

class BasicService: Service() {

    override fun onCreate() {
        super.onCreate()
        Log.d("Basic Service","OnCreate")
    }

    // runs when someone calls startService(intent)
    // will call multiple times if its alreadt started
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d("Basic Service","onStartCommand")
        Thread{
            Thread.sleep(5000)
            Log.d("Basic Service","BG work finished")
            stopSelf(startId) // everycall to startService() gets a different startId.
                             //Stop me for this particular start request
        }.start()

        return START_NOT_STICKY
        /**
         * START_NOT_STICKY:
         * If Android kills the Service, don't recreate it automatically unless something explicitly
         * starts it again.the work isn't important enough to restart automatically.
         * -------------------------------------------------------------
         * START_STICKY:
         * If Android kills the Service, Android may recreate the Service later
         * The original Intent is not guaranteed to be redeliver
         * So after recreation:intent == null can happen
         *  -------------------------------------------------------------
         *  START_REDELIVER_INTENT:
         *  If Android kills the Service before it finishes, recreate it and redeliver the last Intent.
         */

    }

    // runs when service is stooped/destroyed
    override fun onDestroy() {
        super.onDestroy()
        Log.d("Basic Service","onDestroy")

    }
    override fun onBind(p0: Intent?): IBinder? {
        return null
    }
}