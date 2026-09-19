import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

/**
 * try {
 *     launch {
 *         throw RuntimeException("Failed")
 *     }
 * } catch (e: Exception) {
 *     println("Caught")
 * }
 *
 * does not necessarily catch the exception the way you might expect.
 * Because launch starts a coroutine. The exception occurs inside that coroutine, not synchronously at the launch() call.
 *
 * The safer/simple approach is:
 *
 * launch {
 *     try {
 *         throw RuntimeException("Failed")
 *     } catch (e: Exception) {
 *         println("Caught")
 *     }
 * }
 *For Async
 * val deferred = async {
 *     throw RuntimeException("Failed")
 * }
 * The failure is associated with the Deferred.
 * You normally observe it through:
 * try {
 *     val result = deferred.await()
 * } catch (e: Exception) {
 *     println("Caught")
 * }
 * ------------------------------------------------------------------------------------------------
 * val handler = CoroutineExceptionHandler { _, exception ->
 *     println("Caught: ${exception.message}")
 * }
 * CoroutineScope(handler).launch {
 *     throw RuntimeException("Boom")
 * }
 * The handler can handle an uncaught exception from a coroutine.
 * But here's the important interview point:
 * CoroutineExceptionHandler is not a replacement for try/catch.
 * It is primarily a last-resort handler for uncaught exceptions.
 * For recoverable operations, you'd generally handle the exception explicitly.
 * But putting a handler on a child doesn't magically prevent parent cancellation.
 * ------------------------------------------------------------------------------------
 * Cancellation causes a CancellationException internally.
 * Because cancellation is usually intentional:
 *
 * User leaves screen
 *        ↓
 * ViewModel/lifecycle cancelled
 *        ↓
 * network coroutine cancelled
 *
 * That's not an error.
 *
 * It's normal lifecycle behavior.
 * try {
 *     delay(5000)
 * } catch (e: Exception) {
 *     println("Something went wrong")
 * }
 *
 * This catches CancellationException too, because it is an exception.
 *
 * That can accidentally swallow cancellation.
 *
 * Then your coroutine might continue doing work when it was supposed to stop.
 *
 * So in coroutine code, be careful with broad:
 *
 * catch (e: Exception)
 *
 * If you catch broadly, cancellation may need to be rethrown:
 *
 * catch (e: CancellationException) {
 *     throw e
 * } catch (e: Exception) {
 *     // actual failure
 * }
 *  ------------------------------------------------------------------------------------
 *launch {
 *     try {
 *         delay(5000)
 *     } finally {
 *         println("Cleaning up")
 *     }
 * }
 *
 * Then cancelling the coroutine can still execute the cleanup.finally {
 *     withContext(NonCancellable) {
 *         saveSomething()
 *     }
 * }
 *
 * Why?
 *
 * Once the coroutine is cancelled, a normal suspending operation inside finally can immediately see the cancellation.
 *
 * NonCancellable provides a context where that cleanup can complete.
 *
 * NonCancellable is used for necessary cleanup that must complete even though the coroutine has been cancelled.
 *   ------------------------------------------------------------------------------------*
 *                              	coroutineScope	    supervisorScope         	      SupervisorJob
 * Creates structured scope?	        ✅	                    ✅	                        Job used in a scope
 * Child failure affects siblings?	    Usually yes	            No	                         No
 * Cancellation propagates downward?	✅                   	✅	                        ✅
 * Main purpose	                        One unit of work	Independent sibling failures	Supervisor-style Job hierarchy
 *
 * CoroutineScope
 * → "We're one team. If one fails, the operation fails."
 *
 * supervisorScope
 * → "We're a team, but each child can fail independently."
 *
 * SupervisorJob
 * → "Make this Job hierarchy supervisor-like."
 * A Job that provides supervisor-style failure behavior and can be used to create a longer-lived scope.
 */

fun main() = runBlocking {

    val job = launch {
        try{
            throw RuntimeException("Exception")
        }catch (e: Exception){
            println("Caught")
        }
    }

     val handler = CoroutineExceptionHandler { _, exception ->
                         println("Handler: ${exception.message}")
                    }
    val job2 =launch(handler) {
            throw RuntimeException("Exception")
    }

    val job3 = launch {
        try {
            delay(5000.milliseconds)
        } finally {
            println("Cleanup")
        }
    }
}

/**
 * try/catch is used for handling recoverable exceptions, while CoroutineExceptionHandler handles
 * uncaught exceptions at the coroutine boundary,especially for root launch coroutines.
 *
 * CancellationException is an exception. It is specifically used to signal coroutine cancellation.
 * Cancellation is normal coroutine control flow, not necessarily an application failure.
 * so it should generally be rethrown rather than swallowed, otherwise cancellation may not propagate correctly.
 *
 *
 */