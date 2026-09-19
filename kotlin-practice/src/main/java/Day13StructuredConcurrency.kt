import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.supervisorScope
import kotlin.time.Duration.Companion.milliseconds

/**
 * Structured concurrency gives coroutines a clear parent/child ownership and lifecycle,
 * rather than making every coroutine independent. It also makes cancellation, completion, and failures predictable
 * 
 * Instead of creating unrelated scopes everywhere:
 * CoroutineScope(...)
 *     └── coroutine
 *
 * CoroutineScope(...)
 *     └── coroutine
 * we want:
 * Parent coroutine
 *       │
 *       ├── Child coroutine 1
 *       ├── Child coroutine 2
 *       └── Child coroutine 3
 * The parent owns the children.
 * This creates a structured hierarchy.
 *
 * runBlocking
 *     │
 *     └── launch
 * runBlocking creates the parent coroutine.
 * launch creates a child.
 * That means the child belongs to the parent's coroutine hierarchy.
 * The parent waits for its child.
 * Parent starts
 *      ↓
 * Child starts
 *      ↓
 * Parent body reaches end
 *      ↓
 * Parent waits for child
 *      ↓
 * Child finishes
 *      ↓
 * Parent completes
 *
 * That's structured concurrency.
 *
 * Parent cancellation → children cancellation
 * This is one of the most important rules.
 * Parent
 *  ├── Child A
 *  └── Child B
 *
 * If the parent is cancelled:  Cancellation propagates downward.
 *
 * Parent ❌
 *   ↓
 * Child A ❌
 * Child B ❌
 *
 * ViewModel
 *     │
 *     └── viewModelScope
 *            │
 *            ├── loadUser
 *            ├── loadPosts
 *            └── observeDatabase
 *
 * When the ViewModel is destroyed:
 * ViewModel destroyed
 *        ↓
 * viewModelScope cancelled
 *        ↓
 * child coroutines cancelled
 *
 * You don't have to manually track every coroutine and cancel every one individually.
 * That's one of the major benefits of structured concurrency.
 *
 * Suppose:
 *
 * Parent
 *  ├── Child A
 *  └── Child B
 *
 * Child A throws an exception.
 * What happens to B?
 *
 * With normal structured concurrency:
 *
 * Child A 💥
 *    ↓
 * Parent fails
 *    ↓
 * Child B ❌
 *
 * The failure propagates upward to the parent, and the parent cancels its other children.
 * This is the default behavior.
 * And this is where: supervisorScope
 * enters the story.
 * Supervisor
 *      │
 *  ┌───┴────┐
 *  ↓        ↓
 * A 💥     B ✅
 *
 * A's failure does not automatically cancel B.
 * This is useful when sibling operations should be independent.
 *
 * coroutineScope
 * Child fails
 *     ↓
 * Scope fails
 *     ↓
 * Sibling children cancelled
 *
 * supervisorScope
 * Child fails
 *     ↓
 * That child fails
 *     ↓
 * Sibling children continue
 *
 * coroutineScope treats child failures as affecting the whole scope,
 * while supervisorScope isolates failures between sibling coroutines.
 *
 * val scope = CoroutineScope(
 *     SupervisorJob() + Dispatchers.Main
 * )
 *
 * This means child failures don't automatically cancel their siblings.
 */

fun main() = runBlocking {

    val parent = launch {

        launch {
            repeat(10) {
                println("Child A working")
                delay(500.milliseconds)
            }
        }

        launch {
            repeat(10) {
                println("Child B working")
                delay(500.milliseconds)
            }
        }
    }

    delay(2000.milliseconds)

    parent.cancel() // childs also cancelled

    val job = coroutineScope { // A failed and hence B also stopped

        launch {
            delay(1000.milliseconds)
            println("Child A")
            throw RuntimeException("A failed")
        }

        launch {
            repeat(10) {
                println("Child B working")
                delay(500.milliseconds)
            }
        }
    }

   val job2 = supervisorScope { // A failed but B continued to work

        launch {
            delay(1000.milliseconds)
            println("Child A")
            throw RuntimeException("A failed")
        }

        launch {
            repeat(10) {
                println("Child B working")
                delay(500.milliseconds)
            }
        }
    }
}
