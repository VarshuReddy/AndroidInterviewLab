import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

/**
 * CANCEL():
 * delay() is cancellation-aware.
 * Cancellation doesn't mean:
 * "Kotlin violently kills the thread."
 * Instead:
 * The coroutine cooperates with cancellation.
 * launch {
 *     repeat(1000000000) {
 *         // heavy CPU work
 *     }
 *     println("Finished")
 * }
 * If we do: job.cancel()
 * the coroutine may continue running if the work isn't checking cancellation and isn't hitting a cancellable suspension point.
 * That's why cancellation is called cooperative.
 * Cancellation-aware functions
 * delay()
 * yield()
 * withContext()
 * participate in cancellation.
 *
 * launch {
 *     delay(5000)
 *     println("Finished")
 * }
 * is easy to cancel.
 *
 * ISACTIVE
 *
 * For long-running work:
 * launch {
 *     while (isActive) {
 *         doWork()
 *     }
 * }
 *
 * When cancelled:
 *
 * isActive
 *    ↓
 * false
 *    ↓
 * loop stops
 *
 * ENSUREACTIVE():
 * You can explicitly check:
 * launch {
 *     while (true) {
 *         doWork()
 *         ensureActive()
 *     }
 * }
 * If cancellation happened, ensureActive() throws a cancellation exception and stops the coroutine.
 * You'll see this pattern with CPU-heavy loops.
 *
 * cancel()
 * → "Stop."
 *
 * cancelAndJoin()
 * → "Stop, and I'll wait until you're actually done."
 */

fun main() = runBlocking {
    val job = launch{
        while (isActive){
            println("Working")
            delay(500.milliseconds)
        }
    }
    delay(1600.milliseconds)
    job.cancelAndJoin()
//    job.cancel()
}