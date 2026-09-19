import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext

/**
 * A dispatcher determines where/how a coroutine is dispatched for execution.
 * Dispatchers.Main:Used for UI-related work.
 * Dispatchers.IO :For blocking I/O operations(network/database/file)
 * IO = waiting for external resources
 * Dispatchers.Default :
 * For CPU-intensive work: (sorting/ large calculations/ processing/ parsing)
 * Unconfined
 * It starts the coroutine in the current call frame and doesn't confine execution to a specific dispatcher.
 * After suspension, its continuation can resume in whatever thread the suspending function uses.
 */

fun main() = runBlocking {
    val job = launch(Dispatchers.Default){
        println(Thread.currentThread().name)
    }

    withContext(Dispatchers.IO){
        println(Thread.currentThread().name)
    }

}
/**
 * launch(Dispatchers.IO) {
 *     doSomething()
 * }
 * "Start another coroutine and let it run on IO."
 * Returns:
 * Job
 * withContext(Dispatcher)
 * val result = withContext(Dispatchers.IO) {
 *     doSomething()
 * }
 *
 * "Run this block in IO context, wait for its result, then continue."
 * Returns:
 * result of the block
 * launch
 * → new coroutine
 * → Job
 * → doesn't give you the block's result
 *
 * withContext
 * → changes context for block
 * → waits for block
 * → gives you result
 */