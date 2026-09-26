package com.project.compose_practice

import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember

/**
 * var count by remember {
 *     mutableStateOf(0)
 * }
 *
 * And you only care whether the count is even:
 * val isEven = count % 2 == 0
 *
 * Every time count changes:
 * 0 → 1 → 2 → 3 → 4
 * isEven gets recalculated every time.
 *
 * But derivedStateOf lets Compose track a derived value and only notify consumers when that derived value actually changes.
 * val isEven by remember {
 *     derivedStateOf {
 *         count % 2 == 0
 *     }
 * }
 * derivedStateOf creates state derived from other Compose state and helps avoid unnecessary
 * recomposition when the derived result hasn't changed.
 *
 * It's particularly useful when:
 *
 * the source state changes frequently
 * the derived result changes less frequently
 * recomposition based on the source changing directly would be unnecessary.
 */

@Composable
fun DerivedState(){
    val listState = rememberLazyListState()

    val showButton by remember {
        derivedStateOf {
            listState.firstVisibleItemIndex > 0
        }
    }
}