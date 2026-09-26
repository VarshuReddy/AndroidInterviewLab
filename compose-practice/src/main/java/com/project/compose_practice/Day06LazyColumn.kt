package com.project.compose_practice

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

/**
 * LazyColumn is lazy,Compose creates/composes the children as needed and is designed for potentially large lists.
 * Compose doesn't necessarily know that:
 * Alice = user 1
 * Bob = user 2
 * Charlie = user 3
 * are the same logical items when the list changes.
 *
 * That's where keys come in:
 * items( items = users, key = { user -> user.id }) { user ->Text(user.name)}
 *
 * Now Compose has identity:
 *
 * id 1 → Alice
 * id 2 → Bob
 * id 3 → Charlie
 *
 * This becomes VERY important when items:
 * move
 * are inserted
 * are removed
 * contain remembered state
 * are animated
 * ------------------------------------------------------------------------------------------------------
 * rememberLazyListState
 * If you want to observe/control a LazyColumn's scroll:
 * firstVisibleItemIndex
 *     ↓
 * which item is currently first?
 *
 * firstVisibleItemScrollOffset
 *     ↓
 * how far has that item scrolled?
 * ------------------------------------------------------------------------------------------------------
 * Pagination:
 * LaunchedEffect(listState) {
 *     snapshotFlow {
 *         listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index
 *     } .distinctUntilChanged()
 *         .collect { lastVisibleIndex ->
 *             if (lastVisibleIndex >= users.lastIndex - 5) {
 *                 viewModel.loadNextPage()
 *             }
 *         }
 * }
 * WHY SNAPSHOT :listState is Compose snapshot state.We want to observe changes to a Compose state read and
 * turn those changes into a Kotlin Flow.
 * Because reaching the bottom doesn't happen just once.
 * The composable/list can continue producing scroll-state changes while you're sitting at the bottom.
 * So pagination needs deduplication + loading protection.
 */
data class User(
    val id: Int,
    val name: String
)
@Composable
fun UserList() {

//Compose performs better when it can establish that inputs are stable and won't unexpectedly change.
    val users = listOf(
        User(1, "Alice"),
        User(2, "Bob"),
        User(3, "Charlie")
    )

    val listState = rememberLazyListState()

    LazyColumn(state = listState) {
       items(users){ // itemsindexed for index too
           var expanded by remember {
               mutableStateOf(false)
           }
           Text(text = it.name)
       }

   }
}