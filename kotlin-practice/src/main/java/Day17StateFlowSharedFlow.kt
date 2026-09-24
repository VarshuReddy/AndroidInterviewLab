import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.time.delay
import kotlin.time.Duration.Companion.milliseconds

/**
 * A StateFlow represents current state. : "Here is the latest state."
 * val state = MutableStateFlow(0)
 * At this moment:
 * Current state = 0
 * state.value = 1
 * Current state = 1
 *
 *
 * Normal cold Flow:
 * val numbers = flow {
 *     emit(1)
 *     emit(2)
 * }
 * A collector starts the Flow.
 *
 * But:
 * val state = MutableStateFlow(10)
 * already has a value.
 * Therefore:
 * state.collect {
 *     println(it)
 * }
 * can immediately receive: 10 without doing state.emit(10)
 * Because 10 is the current state.
 * -----------------------------------
 * StateFlow is for the latest state, not a guaranteed history of every state transition.
 *
 * For example:
 * val uiState = MutableStateFlow(UiState.Loading)
 * uiState.value = UiState.Success(users)
 *
 * A new collector joining later doesn't need to know that Loading happened.
 * It needs: "What is the UI state NOW?"
 * So it gets:
 * Success(users)
 * That's exactly what StateFlow is designed for.
 *--------------------------------------------------
 * StateFlow uses strong equality-based conflation.
 * If the new value is equal to the current value, there is no new observable state change.
 * Current = 0
 * set 0
 *  ↓
 * same state → no new emission
 *
 * set 1
 *  ↓
 * new state → emission
 *-------------------------------------------------*-------------------------------------------------*------------------------
 *              FLOW
 *                │
 *        ┌───────┴────────┐
 *        │                │
 *     STATE             EVENT
 *        │                │
 *  StateFlow          SharedFlow
 *        │                │
 * current value       emissions/events
 * initial value       no required initial value
 * latest state        configurable replay
 * conflated           configurable buffering
 *
 * StateFlow
 * val uiState = MutableStateFlow(UiState.Loading)
 * "What is the state right now?"
 *
 * SharedFlow
 * val events = MutableSharedFlow<UiEvent>()
 * "Something happened."
 * events.emit(UiEvent.ShowSnackbar("Saved"))
 *-------------------------------------------------*-------------------------------------------------*
 * val events = MutableSharedFlow<String>(
 *     replay = 2
 * )
 *
 * Now imagine:
 *
 * emit A
 * emit B
 * emit C
 *
 * The SharedFlow remembers the latest 2 emissions:
 *
 * [B, C]
 *
 * Now a new collector starts.
 * It receives:
 * B
 * C
 *
 * It doesn't receive A because A has fallen outside the replay window.
 *StateFlow
 *     =
 * SharedFlow with state semantics
 *
 * Use StateFlow for:  What is true right now?
 * Loading
 * Content
 * Error
 * Selected tab
 * Current user
 * Current form state
 * Search query
 *
 * Use SharedFlow for events such as:   What happened?
 * Show Snackbar
 * Show Toast
 * Navigate
 * Open dialog
 * Trigger one-time UI action
 *
 * 	                        StateFlow	                     SharedFlow
 * Purpose	                Current state	                 Broadcast emissions/events
 * Initial value	        Required	                     Not required
 * New collector	        Gets current value immediately	Gets replayed values according to replay
 * Replay	                Always latest state             	Configurable
 * Equal values	             Conflated	                    Can emit repeated equal values
 * Typical Android use	     UI state	                       UI events
 * Example	                 Loading/Success/Error      	Snackbar/navigation
 *
 */

fun main() = runBlocking {

   /*
   val state = MutableStateFlow(0)

    println("Before")

    state.collect {
        println("Received: $it")
    }

    println("After")  // after is not printed

       collect() is a terminal, suspending operation. A StateFlow never completes on its own.

        collect starts
           ↓
        immediately receives current state 0
           ↓
        keeps waiting for future state changes
           ↓
        never completes
           ↓
        "After" never executes

        That's why you normally collect a StateFlow inside a lifecycle/scope:

        lifecycleScope.launch {
            state.collect {
                render(it)
            }
        }
        The coroutine/scope controls the lifetime of that collection.
    */

    val state2 = MutableStateFlow(0)

    launch {
        state2.collect {
            println("Collector: $it") // prints 0 but not sure if all 3 are printed
        }
    }

    delay(100.milliseconds)

    state2.value = 1
    state2.value = 2
    state2.value = 3
    /**
     * StateFlow is conflated.
     *
     * Imagine:
     *
     * state.value = 1
     * state.value = 2
     * state.value = 3
     *
     * happening faster than the collector can process them.
     *
     * StateFlow cares about the latest state
     *
     * So intermediate states can be skipped.
     *
     * Conceptually:
     *
     * 0 → 1 → 2 → 3
     *          ↑
     *       collector
     *
     * If the collector isn't able to observe 1 before the state advances, it may simply observe:
     *
     * 0 → 3
     *
     * rather than:
     *
     * 0 → 1 → 2 → 3
     * But why might you see all three when you run it?
     *
     * Because your collector may be scheduled quickly enough that it observes each update.
     *
     * So your output can be:
     *
     * 0
     * 1
     * 2
     * 3
     *
     * but you cannot build code assuming every intermediate StateFlow value will always be observed.
     */

    val events = MutableSharedFlow<String>()

    events.emit("X")
    events.emit("Y")

    launch {
        events.collect {
            println("Collector: $it")
        }
    }

    delay(100.milliseconds)

    events.emit("A")
    events.emit("B")
    events.emit("C")  // all 3 printed not X not Y

    val events2 = MutableSharedFlow<String>(
        replay = 2
    )

    events2.emit("AA")
    events2.emit("BB")
    events2.emit("CC")

    val j = launch {
        events2.collect {
            println("Collector: $it") // CC D
        }
    }
    events2.emit("D")

}
/**
 * MutableSharedFlow<String>(replay = 1)
 *
 * Timeline:
 *
 * STARTED
 *   ↓
 * A emitted → UI gets A
 *
 * STOPPED
 *   ↓
 * B emitted → no active collector
 *   ↓
 * replay cache keeps B
 *
 * STARTED
 *   ↓
 * new collector
 *   ↓
 * UI gets B
 *
 * ✅ Correct.
 *
 * If replay = 0, the new collector would not receive that old B.
 * replay = 1
 *
 * doesn't mean:
 *
 * "every collector gets exactly one value."
 *
 * It means:
 *
 * Keep the latest one emission in the replay cache for future collectors.
 */
