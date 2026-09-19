import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

/**
 * LAUNCH
 * launch starts a coroutine and returns a:
 * Job
 * A Job represents the coroutine's lifecycle.Used to control it.
 * val job = launch {
 *     delay(3000)
 *     println("Done")
 * }
 * job.cancel()
 * can cancel it.
 *
 * job.join()
 * can suspend the current coroutine until that job completes.
 *
 * ASYNC
 * the coroutine needs to return a result.
 * val deferred( Deferred<Int>) = async {
 *     10 + 20
 * }
 * val result = deferred.await()
 *
 * Job
 *  └── lifecycle/control
 *
 * Deferred<T>
 *  ├── lifecycle/control
 *  └── future result T
 *
 *   SEQUENTIAL  vs CONCURRENT WORK
 *
 *   val user = async { fetchUser() }
 * val result = user.await()
 * await() means:
 * "Wait for this async operation to finish and give me its result."
 *
 * val job = launch {
 *     delay(3000)
 *     println("Done")
 * }
 * job.join()
 *
 * "Wait for this coroutine to finish." But there's no result.
 */

fun main() = runBlocking {

    val user = async { fetchUser() }
    val post = async { fetchPosts() }

    val userresult = user.await()
    val postresult = post.await()

    val job = launch {
        delay(5000.milliseconds)
        println("Finished")
    }
    delay(1000.milliseconds)
    job.cancel() // finish doesnt print if <5s

}

suspend fun fetchUser(): String{
    delay(2000.milliseconds)
    println("user")
    return "User"
}

suspend fun fetchPosts(): String{
    delay(3000.milliseconds)
    println("posts")
    return "Posts"
}