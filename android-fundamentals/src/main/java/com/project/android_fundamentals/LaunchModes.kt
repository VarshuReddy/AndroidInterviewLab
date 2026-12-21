package com.project.android_fundamentals

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.StateFlow

/**
 * ====================================================================================
 * 1. ACTIVITY LAUNCH MODES (Back Stack Behavior)
 * ====================================================================================
 * Configured in AndroidManifest.xml: android:launchMode="..."
 *
 * 1. standard (Default)
 *    Always creates a new instance on top of the current task.
 *    Stack: [A, B] ──(launch B)──▶ [A, B, B]
 *
 * 2. singleTop
 *    If the Activity is ALREADY at the top of the stack, reuse it and call `onNewIntent()`.
 *    Otherwise, create a new instance.
 *    Stack: [A, B] ──(launch B)──▶ [A, B] (onNewIntent called!)
 *    Stack: [B, A] ──(launch B)──▶ [B, A, B] (new instance, because B wasn't on top)
 *    Use case: Notifications or search screens receiving new queries.
 *
 * 3. singleTask
 *    Only ONE instance exists in the task. If it's already in the stack, Android DESTROYS
 *    all activities above it and calls `onNewIntent()`.
 *    Stack: [A, B, C, D] ──(launch B)──▶ [A, B] (C and D are popped & destroyed!)
 *    Use case: Home / Dashboard screen.
 *
 * 4. singleInstance
 *    Same as singleTask, EXCEPT no other activities can share its task (isolated in its own task).
 *    Use case: In-call screen, launcher, or alarm screen.
 *
 * Common Intent Flags (Dynamic runtime equivalent):
 * - FLAG_ACTIVITY_SINGLE_TOP ──▶ acts like singleTop
 * - FLAG_ACTIVITY_CLEAR_TOP  ──▶ pops everything above target Activity (combined with SINGLE_TOP = singleTask)
 * - FLAG_ACTIVITY_NEW_TASK or FLAG_ACTIVITY_CLEAR_TASK ──▶ wipes entire back stack (e.g., Logout -> LoginScreen)
 */

/**
 * ====================================================================================
 * 2. CONFIGURATION CHANGE vs PROCESS DEATH (`SavedStateHandle`)
 * ====================================================================================
 *
 * Event                          | ViewModel | rememberSaveable | SavedStateHandle
 * -------------------------------|-----------|------------------|-----------------
 * Screen Rotation / Dark Mode    | Survives  | Survives         | Survives
 * System-initiated Process Death | DESTROYED | Survives         | Survives
 * User swipes app away (Force)   | DESTROYED | Destroyed        | Destroyed
 *
 * Why does Process Death happen?
 * User puts your app in background ──▶ Opens camera/game ──▶ Android kills your process for RAM
 * ──▶ User switches back to your app ──▶ Android recreates Activity, but ViewModel is brand new!
 *
 * Solution: Inject `SavedStateHandle` into your ViewModel.
 * It reads/writes to the Activity's savedInstanceState Bundle automatically!
 */
class CheckoutViewModel(
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    companion object {
        private const val KEY_PROMO_CODE = "promo_code"
    }

    // Automatically survives BOTH rotation AND system process death!
    val promoCode: StateFlow<String> =
        savedStateHandle.getStateFlow(key = KEY_PROMO_CODE, initialValue = "")

    fun onPromoCodeChanged(newCode: String) {
        savedStateHandle[KEY_PROMO_CODE] = newCode
    }
}