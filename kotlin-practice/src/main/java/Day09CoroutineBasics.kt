/**
 * Traditionally Android had threads for this.
 * You could create a thread:
 * Thread {
 *     val result = downloadHugeFile()
 * }.start()
 * But managing threads directly becomes cumbersome.
 * Coroutines provide a much easier way to write asynchronous code.
 *
 * A coroutine is a lightweight unit of work that can suspend and resume.
 * A thread is an actual execution resource provided by the OS/runtime.
 * Many coroutines can run using the same thread.
 *
 * Thread 1
 *  ├── Coroutine A
 *  ├── Coroutine B
 *  └── Coroutine C
 *
 * Thread 2
 *  ├── Coroutine D
 *  └── Coroutine E
 *
 *  What does suspend mean?
 * It means the function can suspend its execution without blocking the underlying thread.
 * A suspend function can only be called from another suspend function or from inside a coroutine.
 * * suspend fun fetchUser(): User {
 *     delay(2000)
 *     return User(...)
 * }
 *
 * During:
 * delay(2000)
 *
 * the coroutine is suspended.
 *
 * The thread isn't necessarily sitting there doing nothing waiting for two seconds.
 *
 * Another coroutine can use that thread.
 *
 * delay() suspends a coroutine without blocking the thread, whereas Thread.sleep() blocks the thread.
 *
 * CoroutineScope
 *
 * A coroutine needs a scope.
 * CoroutineScope
 *        │
 *        ├── Coroutine A
 *        ├── Coroutine B
 *        └── Coroutine C
 *
 * The scope defines the context/lifetime in which those coroutines live.
 *
 * A CoroutineScope is a scope in which coroutines are launched and whose lifetime can be used to manage them.
 */
import kotlinx.coroutines.*
import kotlin.time.Duration.Companion.milliseconds

fun main() = runBlocking {
//    Because main() itself isn't a coroutine.
//    runBlocking creates a coroutine and blocks the current thread until its coroutine work finishes.
//    This makes it useful for small examples/tests.
    println("Start")
    delay(3000)
    println("Finish")

    val job1 = launch {
        println("start1")
        delay(3000)
        println("finish1")
    }
    val job2 = launch {
        println("start2")
        delay(1000)
        println("finish2")
    }
    job1.join()
    job2.join()
}

