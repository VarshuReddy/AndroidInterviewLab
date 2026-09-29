package com.project.android_fundamentals.workmanager

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import kotlinx.coroutines.delay
import java.io.IOException
import kotlin.time.Duration.Companion.milliseconds

/**
 * doWork(): Result
 *
 * WorkManager calls this when it actually executes the worker.
 * success → finished
 *
 * failure → don't retry automatically
 *
 * retry   → try again later
 *
 * Button
 *  ↓
 * Create WorkRequest
 *  ↓
 * enqueue()
 *  ↓
 * WorkManager
 *  ↓
 * SyncWorker.doWork()
 *  ↓
 * Result.success()
 *------------------------------------------------------------------------------------
 * BACKOFF POLICY
 * LINEAR
 * 10s → 20s → 30s → 40s
 * EXPONENTIAL
 * 10s → 20s → 40s → 80s → ...
 *
 * Useful for network/server failures because you don't want to hammer the server repeatedly.
 *
 * Important: Backoff applies when you return Result.retry(). It isn't a general delay mechanism.
 * ------------------------------------------------------------------------------------
 * Input Data
 * → information given TO Worker
 *
 * Output Data
 * → small information returned FROM Worker
 * -----------------------------------------------------------------------------------
 * workManager.enqueueUniqueWork(
 *     "sync_work",
 *     ExistingWorkPolicy.KEEP,
 *     request
 * )
 *
 * Now "sync_work" becomes the unique name.
 * KEEP:
 * If work with that name already exists
 *
 * Existing work?
 *     YES → don't enqueue new one
 * REPLACE
 * Existing work?
 *     YES → cancel existing
 *            enqueue new one
 *
 * There are also:
 *
 * APPEND
 * APPEND_OR_REPLACE
 *------------------------------------------------------------------------------------
 * Multiple requests
 * val download = OneTimeWorkRequestBuilder<DownloadWorker>()
 *     .build()
 *
 * val process = OneTimeWorkRequestBuilder<ProcessWorker>()
 *     .build()
 *
 * val upload = OneTimeWorkRequestBuilder<UploadWorker>()
 *     .build()
 *
 * workManager
 *     .beginWith(download)
 *     .then(process)
 *     .then(upload)
 *     .enqueue()
 * -------------------------------------------------------------------
 * workManager.cancelWorkById(workId)
 *
 * |                           | WorkManager                | Service                        |
 * | ------------------------- | -------------------------- | ------------------------------ |
 * | Purpose                   | Deferrable background work | Ongoing operation              |
 * | Persistent scheduling     | ✅                          | Not its primary purpose        |
 * | Constraints               | ✅ Built-in                 | You manage them                |
 * | Retry                     | ✅ Built-in                 | You manage it                  |
 * | One-time work             | ✅                          | Possible, but often wrong tool |
 * | Periodic work             | ✅                          | Not its main purpose           |
 * | User-visible ongoing work | ❌                          | Foreground Service             |
 * | Example                   | Database sync              | Music playback                 |
 *
 */
class SyncWorker(appContext: Context, params: WorkerParameters) :
    CoroutineWorker(appContext, params) {
    override suspend fun doWork(): Result {
        return try {
            val fileId =
                inputData.getInt("fileId", -1)
//            syncData()
            Log.d("Sync","work started")

            Result.success(
                workDataOf("uploadedId" to 42)
            )

        } catch (e: IOException) {
            Result.retry()

        } catch (e: Exception) {
            Result.failure()
        }

    }
}