package com.project.android_fundamentals

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import com.project.android_fundamentals.services.BasicService
import com.project.android_fundamentals.services.ForegroundService
import com.project.android_fundamentals.ui.theme.AndroidInterviewLabTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidInterviewLabTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )


                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    Row{
        Button(onClick = {
            val intent = Intent(context, ForegroundService::class.java)
            context.startService(intent)
            ContextCompat.startForegroundService(context,intent)
        }){
            Text(text = "Start Service")
        }
        Button(
            onClick = {

                val intent = Intent(
                    context,
                    ForegroundService::class.java
                )

                context.stopService(intent)
            }
        ) {
            Text("Stop Service")
        }

        /**  BOUND SERVICE
         * val connection = object : ServiceConnection {
         *
         *     override fun onServiceConnected(
         *         name: ComponentName?,
         *         service: IBinder?
         *     ) {
         *         // Service connected
         *     }
         *
         *     override fun onServiceDisconnected(
         *         name: ComponentName?
         *     ) {
         *         // Connection lost
         *     }
         * }
         * bindService(
         *     intent,
         *     connection,
         *     Context.BIND_AUTO_CREATE
         * )
         *
         * And when we're finished:
         *
         * unbindService(connection)
         */
        /**  BROADCAST RECEIVER
        Button(
            onClick = {
                val intent = Intent("com.example.ACTION_TEST")
                sendBroadcast(intent)
            }
        ) {
            Text("Send Broadcast")


             * sendBroadcast("com.example.ACTION_TEST")
             *                     ↓
             *               MyReceiver
             *                     ↓
             *                onReceive()
             *
             * DYNAMIC REGISTER:
             * val receiver = MyReceiver()
             *
             * val filter = IntentFilter(
             *     "com.example.ACTION_TEST"
             * )
             *
             * registerReceiver(
             *     receiver,
             *     filter
             * )
             * And when you're finished:
             *
             * unregisterReceiver(receiver)
             */
        }
    }



}

