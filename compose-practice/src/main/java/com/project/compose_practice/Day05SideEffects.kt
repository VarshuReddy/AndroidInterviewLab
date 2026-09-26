package com.project.compose_practice

/**
 * Because composables can execute/recompose multiple times.
 * Side-effect APIs give you controlled places to interact with the outside world.
 * ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ---- ----
 * LaunchedEffect: launches a coroutine when a composable enters the composition and restarts it when its keys change.
 * Use it when you need to launch a coroutine tied to the composable's lifecycle.
 * LaunchedEffect(key)
 *         ↓
 * Composable enters composition
 *         ↓
 * coroutine starts
 *
 * If the key changes:
 * old coroutine → cancelled
 * new coroutine → started
 *
 * If the composable leaves composition: coroutine → cancelled
 * ------------------------------------------------------------------------------------------------------------
 * rememberCoroutineScope : use it when an event happens inside the UI and you need to launch a coroutine.
 *
 *  val scope = rememberCoroutineScope()
 *             scope.launch {
 *                 delay(1000)
 *                 println("Done")
 *             }
 * LaunchedEffect
 *     ↓
 * "Start this because composition/key changed."
 *
 * rememberCoroutineScope
 *     ↓
 * "Give me a scope so I can start this because the user did something."
 * ------------------------------------------------------------------------------------------------------------
 * DisposableEffect : is used for effects that require cleanup when the composable leaves the composition or its keys change.
 * DisposableEffect(Unit) {
 *     val listener = createListener()
 *     registerListener(listener)
 *     onDispose {
 *         unregisterListener(listener)
 *     }
 * }
 * enter composition
 *       ↓
 * register
 *       ↓
 * ...
 *       ↓
 * leave / key changes
 *       ↓
 * cleanup
 *Common examples: lifecycle observers,listeners,broadcast receivers,sensors,callbacks
 * ------------------------------------------------------------------------------------------------------------
 *  SideEffect{
 *     analytics.setUserProperty("screen", "Home")
 * }
 *
 * SideEffect runs after a successful composition.
 * ------------------------------------------------------------------------------------------------------------
 * produceState
 * external/async source
 *         ↓
 * Compose State
 *
 * @Composable
 * fun UserName(): State<String> {
 *     return produceState(initialValue = "Loading...") {
 *         val result = repository.getUserName()
 *         value = result
 *     }
 *  Now UI can simply do:
 * val name by UserName()
 * Text(name)
 * ------------------------------------------------------------------------------------------------------------
 * snapshotFlow: It converts Compose State reads into a Flow.
 * val listState = rememberLazyListState()
 *
 * LaunchedEffect(Unit) {
 *     snapshotFlow {
 *         listState.firstVisibleItemIndex
 *     }
 *     .collect { index ->
 *         println("Index = $index")
 *     }
 * }
 * Compose State
 *      ↓
 * snapshotFlow
 *      ↓
 * Flow
 *      ↓
 * Flow operators
 *      ↓
 * collect
 *
 * Very useful when you want to react to Compose state using Flow operators:
 * snapshotFlow {
 *     listState.firstVisibleItemIndex
 * } .map { it > 0 }
 *     .distinctUntilChanged()
 *     .collect { showButton ->
 *         ...
 *     }
------------------------------------------------------------------------------------------------------------
 * LaunchedEffect	                        Run coroutine tied to composition/key
 * rememberCoroutineScope	                Launch coroutine from UI event
 * DisposableEffect	                            Setup + cleanup
 * SideEffect	                            Run after successful composition
 * produceState                         	Async/external source → Compose State
 * snapshotFlow	                            Compose State → Kotlin Flow
 * rememberUpdatedState                      Latest value without restarting effect
 * ------------------------------------------------------------------------------------------------------------
 * LaunchedEffect(Unit) {
 *     viewModel.loadUsers()
 * }
 * Run this when this composable enters composition. Keep the same effect as long as the key remains Unit.
 * So recomposition doesn't restart it.
 * ------------------------------------------------------------------------------------------------------------
 * val currentOnTimeout by rememberUpdatedState(onTimeout)
 *
 * LaunchedEffect(Unit) {
 *     delay(5000)
 *     currentOnTimeout()
 * }
 *
 * Now the effect itself doesn't restart, but it can access the latest callback.
 * rememberUpdatedState lets a long-running effect use the latest value without restarting the effect.
 * This is especially useful for callbacks inside effects.
 */
