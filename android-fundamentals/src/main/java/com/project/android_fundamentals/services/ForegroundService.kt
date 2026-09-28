package com.project.android_fundamentals.services

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.IBinder

class ForegroundService: Service() {

    companion object{
        private const val CHANNEL_ID ="foreground_service_channel"
        private const val NOTIFICATION_ID = 1001
    }
    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
        val notif = createNotification()
        startForeground(NOTIFICATION_ID,notif)   // makes it foreground service

    }

    private fun createNotification() : Notification{
        return Notification.Builder(this,CHANNEL_ID)
            .setContentTitle("Service Running")
            .setContentText("Foreground service is running")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setOngoing(true)   // represents ongoing work
            .build()
    }

    private fun createNotificationChannel() {
        val channel = NotificationChannel(CHANNEL_ID,"Foreground Service",  //channel creating
            NotificationManager.IMPORTANCE_LOW)
        val manager = getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(channel)            // register with android
    }

    override fun onStartCommand(
        intent: Intent?,
        flags: Int,
        startId: Int
    ): Int {

        return START_NOT_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    override fun onDestroy() {
        super.onDestroy()
    }
}