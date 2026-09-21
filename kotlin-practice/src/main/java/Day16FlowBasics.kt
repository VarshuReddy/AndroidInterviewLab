/**
 * Think of a Flow as a pipeline.
 *
 * Producer
 *    │
 *    │ emits
 *    ↓
 *  ┌────────┐
 *  │ Flow   │
 *  └────────┘
 *    │
 *    │ collect
 *    ↓
 * Collector
 *
 * Example:
 *
 * val numbers = flow {
 *     emit(1)
 *     emit(2)
 *     emit(3)
 * }
 * This says: "I know how to produce 1, 2, 3." numbers = instructions for producing values
 * It does not mean they have already been produced.
 * Nothing happens yet.
 * numbers.collect {
 *     println(it)
 * }
 * collect()
 *    ↓
 * start flow
 *    ↓
 * emit(1)
 *    ↓
 * collector gets 1
 *
 * emit(2)
 *    ↓
 * collector gets 2
 *
 * emit(3)
 *    ↓
 * collector gets 3
 * --------------------------------------------------------------------------------------------------------------
 * MAP:
 * Transform every emitted value.
 * map does not collect the Flow.
 * numbers.map { it * 10 }.collect { println(it) }
 * It creates another Flow.
 *
 * original Flow
 *       ↓
 *     map
 *       ↓
 * new Flow
 *       ↓
 *   collect
 *--------------------------------------------------------------------------------------------------------------
 * filter : same as collections , filters
 *
 * onEach : lets you perform an action for every emission, while keeping the value in the Flow.
 * Create Flow
 *    ↓
 * map()
 *    ↓
 * filter()
 *    ↓
 * onEach()
 *    ↓
 * nothing happens yet
 *    ↓
 * collect()
 *    ↓
 * 🔥 upstream starts executing
 *--------------------------------------------------------------------------------------------------------------
 * Normal collect:
 *
 * numbers.collect {
 *     process(it)
 * }
 *
 * means:
 *
 * receive 1
 *    ↓
 * finish processing 1
 *    ↓
 * receive/process 2
 *    ↓
 * finish processing 2
 *    ↓
 * receive/process 3
 *
 * Everything gets processed.
 * But:
 *
 * numbers.collectLatest {
 *     process(it)
 * }
 * If a new value arrives while I'm still processing the previous value,
 * cancel the previous collector block and start processing the latest value.
 * Multiple emissions
 *        ↓
 * collectLatest
 *        ↓
 * cancel previous processing
 *        ↓
 * process newest emission
 *--------------------------------------------------------------------------------------------------------------
 * catch:  catches exceptions from the upstream of it.
 * flow
 *     .catch { ... }
 *     .map { ... }
 *     .collect { ... }
 *
 * catch can catch exceptions from flow and operators before it.
 *
 * But it does not generally catch an exception thrown by the downstream collect block.
 * users
 *     .catch { e ->
 *         println("Error: ${e.message}")
 *     }
 *     .collect {
 *         println("User: $it")
 *     }
 *
 * Output:
 *
 * User: A
 * Error: API failed
 *--------------------------------------------------------------------------------------------------------------
 * numbers
 *     .flowOn(Dispatchers.IO)
 *     .collect {
 *         println(Thread.currentThread().name)
 *     }
 *                Dispatchers.IO
 *                       ↓
 * Flow builder → emit
 *                       │
 *                       ↓
 *                  flowOn boundary
 *                       │
 *                       ↓
 *                   Collector
 *                   current context
 *
*  So flowOn changes the execution context of the upstream portion of the Flow.
 *  It does NOT mean:
 * "Everything after this runs on IO."
 *--------------------------------------------------------------------------------------------------------------
 * buffer
 * you can allow the producer and consumer to work more independently:
 *Allows upstream emission and downstream processing to proceed more independently by buffering emitted values.
 * Producer → [buffer] → Consumer
 *
 *--------------------------------------------------------------------------------------------------------------
 * conflate() essentially says:
 *
 * "I don't need every intermediate value. If you're busy, give me the latest available value."
 * 1 → processed
 * 2
 * 3
 * 4
 * 5 → latest available
 *
 * The intermediate values may be skipped. This is different from collectLatest.
 * collectLatest:Controls collector work.
 * processing 1
 *     ↓
 * 2 arrives
 *     ↓
 * cancel processing 1
 *     ↓
 * process 2
 * whereas Conflate:
 * Controls buffering/backpressure between producer and consumer.
 * producer
 *    ↓
 * 1
 * 2
 * 3
 * 4
 * 5
 *    ↓
 * slow consumer
 *    ↓
 * may skip intermediate values
 *--------------------------------------------------------------------------------------------------------------
 * lifecycleScope.launch {
 *     flow.collect {
 *         ...
 *     }
 * }
 *
 * You can also write:
 *
 * flow
 *     .onEach {
 *         println(it)
 *     }
 *     .launchIn(lifecycleScope)
 *
 * launchIn(scope) starts collection in the supplied scope and returns a Job.
 * ------------------------------------------
 * collectLatest
 * Cancel previous processing
 * 1 → processing...
 * 2 arrives
 *    ↓
 * cancel processing 1
 *    ↓
 * process 2
 *
 * buffer
 * Let producer and consumer work more independently
 * Producer → [1, 2, 3] → Consumer
 *
 * conflate
 * Don't bother preserving every intermediate value when consumer is slow
 * Producer: 1 2 3 4 5
 *               ↓
 * Slow consumer
 *               ↓
 * may process 1 → 5
 *
 * So:
 *
 * collectLatest = cancel work
 * buffer        = queue work
 * conflate      = drop intermediate work
 */

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

fun main() = runBlocking {

    val numbers = flow {
        println("Flow started")

        emit(1)
        delay(500.milliseconds)

        emit(2)
        delay(500.milliseconds)

        emit(3)

        println("Flow finished")
    }
    println("Before first collect")
    numbers.collect {
        println("First: $it")
    }
    println("Before second collect")
    numbers.collect {
        println("Second: $it")
    }
    // both collect all 3 numbers

    val numbers2 = flow {
        emit(1)
        delay(100.milliseconds)
        emit(2)
        delay(100.milliseconds)
        emit(3)
    }

    numbers2.collectLatest {
        println("Start $it")

        delay(300.milliseconds)

        println("Finished $it")
    }
    // start all  3 but finishes lst one

    val numbers3 = flow{
        emit(1)
        emit(2)
        throw RuntimeException("Boom")
        emit(3)
    }
    numbers3
        .catch {
            println("Caught: ${it.message}")
        }
        .collect {
            println("Received: $it")
        }
    //Received: 1
    //Received: 2
    //Caught: Boom

    flow {
        println("A: ${Thread.currentThread().name}")
        emit(1)
    }.flowOn(Dispatchers.IO)
        .map {
            println("B: ${Thread.currentThread().name}")
            it * 10
        }
        .collect {
            println("C: ${Thread.currentThread().name}")
        }
    //A: DefaultDispatcher-worker-2
    //B: main
    //C: main
    /* flowOn affects the upstream of itself, not the downstream
    *
              IO
              │
              ▼
        ┌───────────┐
        │ flow { A }│
        └───────────┘
              │
            emit
              │
              ▼
        ── flowOn ──
              │
              ▼
        ┌───────────┐
        │ map { B } │  ← Main
        └───────────┘
              │
              ▼
        ┌──────────────┐
        │ collect { C }│ ← Main
        └──────────────┘
        * */
}


