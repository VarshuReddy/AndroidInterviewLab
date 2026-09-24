import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.runBlocking
import kotlin.collections.emptyList
import kotlin.time.Duration.Companion.milliseconds

/**
 * | Operator/concept       | Think                              |
 * | ---------------------- | ---------------------------------- |
 * | `map`                  | Transform every value              |
 * | `filter`               | Keep matching values               |
 * | `onEach`               | Do something without consuming     |
 * | `collect`              | Receive every emission             |
 * | `collectLatest`        | Cancel previous collector work     |
 * | `buffer`               | Let producer get ahead             |
 * | `conflate`             | Skip intermediate values when slow |
 * | `catch`                | Handle upstream exceptions         |
 * | `flowOn`               | Change upstream execution context  |
 * | `stateIn`              | Cold Flow → StateFlow              |
 * | `shareIn`              | Cold Flow → SharedFlow             |
 * | `combine`              | Latest values from multiple Flows  |
 * | `zip`                  | Pair emissions by position         |
 * | `flatMapLatest`        | Switch to latest inner Flow        |
 * | `distinctUntilChanged` | Remove consecutive duplicates      |
 * | `debounce`             | Wait for a pause before emitting   |
 *
 */
/**
 * With a normal cold Flow:
 *
 * val numbers = flow {
 *     println("Producer")
 *     emit(1)
 *     emit(2)
 * }
 *
 * nothing happens just because you created the Flow.
 * collect() starts the collection. emit() sends values during that collection.
 * ------------------------------------------------------------------------------------
 * numbers.filter { it > 1 }.map { it * 10 }.collect { ... }
 *        UPSTREAM
 *              ↓
 *        ┌───────────┐
 *        │ numbers   │
 *        └─────┬─────┘
 *              ↓
 *           filter
 *              ↓
 *            map
 *              ↓
 *           collect
 *              │
 *              ↓
 *          DOWNSTREAM
* ------------------------------------------------------------------------------------
 *
 *  Cold Flow = nothing happens until collection starts.
 *
 * collect() starts the Flow.
 *
 * The Flow producer executes.
 *
 * emit() sends a value downstream.
 *
 * The collector receives that value.
 *
 * The producer continues.
 *
 * This repeats until the Flow completes or is cancelled.
 * * ------------------------------------------------------------------------------------
 * If the repository represents a continuously changing current state, StateFlow can make sense.
 * If it's exposing a stream of database changes:
 * fun observeUsers(): Flow<List<User>>
 * a cold Flow from Room is perfectly natural.
 *
 * A repository generally shouldn't necessarily own UI state.
 *
 * It's providing data.
 *
 * So:
 *
 * Database
 *     ↓
 * Repository
 *     ↓
 * Flow<List<User>>
 * is a natural boundary.
 *
 * The ViewModel takes that data and turns it into UI state.
 *
 * Repository
 *     ↓
 * Flow<List<User>>
 *     ↓
 * ViewModel
 *     ↓
 * StateFlow<UiState>
 *     ↓
 * UI
 * "This is the current state of my screen."
 *
 * That's a different responsibility.
 *  ------------------------------------------------------------------------------------
 *  SharingStarted.WhileSubscribed(5_000)
 *
 * we're basically saying:
 * "Keep the upstream Flow running while somebody is collecting the StateFlow.
 * When nobody is collecting, wait 5 seconds. If nobody comes back, stop collecting the upstream."
 * "WhileSubscribed controls whether stateIn is actively collecting its upstream."
 *
 */

@OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
fun main() = runBlocking {
    val name = MutableStateFlow("Varshini")
    val age = MutableStateFlow(25)
    combine(name,age){n,a->
       n+"is"+a
   }.collect {
       println(it)
   }

    val query = MutableStateFlow("")

    query.flatMapLatest { q->
        search(q)
    }.collect {
        println(it)
    }

    query
        .debounce(300.milliseconds) // Wait until the user stops typing for 300 ms.
        .distinctUntilChanged() //Don't search the exact same consecutive query twice.
        .flatMapLatest { currentQuery ->   // new query
            search(currentQuery)            //  cancels old search
        }
        .collectLatest {        //If a new result reaches the collector while you're still
            println(it)                 // processing the previous result, cancel the previous UI processing.
        }


   /* val users = repository.getUsers()
        .stateIn(
            scope = viewModelScope,   //Who owns the shared StateFlow?
            started = SharingStarted.WhileSubscribed(5000), //When should the upstream Flow actually be active?
            initialValue = emptyList() //What should the StateFlow contain before the upstream produces its first value?
        )*/
}
fun search(query:String): Flow<String> = flow{
    println("Searching: $query")

    delay(1000.milliseconds)

    emit("Results for $query")
}

