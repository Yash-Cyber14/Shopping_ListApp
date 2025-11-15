package com.example.shoppinglistapp

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import java.util.Random
import java.util.concurrent.TimeUnit

class ImportantNotificationWorker(context: Context, params: WorkerParameters) :
    CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        showNotification(applicationContext, "Important Shopping Items", "Don't forget to buy them!")
        return Result.success()
    }

    private fun showNotification(context: Context, title: String, message: String) {
        val channelId = "important_items_channel"
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Important Items",
                NotificationManager.IMPORTANCE_HIGH
            )
            manager.createNotificationChannel(channel)
        }
        val notification = NotificationCompat.Builder(context, channelId)
            .setContentTitle(title)
            .setContentText(message)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .build()
        manager.notify(Random().nextInt(), notification)
    }
}

// Schedule it once (e.g., in MainActivity.onCreate)
fun scheduleImportantWorker(context: Context) {
    val request = PeriodicWorkRequestBuilder<ImportantNotificationWorker>(10, TimeUnit.MINUTES)
        .build()
    WorkManager.getInstance(context).enqueueUniquePeriodicWork(
        "important_worker",
        ExistingPeriodicWorkPolicy.UPDATE,
        request
    )
}
