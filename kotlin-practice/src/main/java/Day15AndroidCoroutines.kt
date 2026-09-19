import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * viewModelScope ties coroutines to the ViewModel lifecycle,
 * so when the ViewModel is cleared, its coroutines are cancelled automatically.
 * The coroutine belongs to the ViewModel.
 * What happens?
 * Screen created
 *      ↓
 * ViewModel created
 *      ↓
 * viewModelScope.launch
 *      ↓
 * coroutine running
 *      ↓
 * Screen rotates
 *      ↓
 * same ViewModel survives
 *      ↓
 * coroutine continues
 *
 * But eventually:
 *
 * ViewModel no longer needed
 *         ↓
 * ViewModel.onCleared()
 *         ↓
 * viewModelScope cancelled
 *         ↓
 * its child coroutines cancelled
 *
 * This is structured lifecycle ownership.
 *
 * By default:
 *
 * viewModelScope uses a context containing:
 * SupervisorJob + Dispatchers.Main.immediate
 * --------------------------------------------------------------------------------------------------------------
 *Activities and Fragments have:
 *
 * lifecycleScope.launch {
 *     delay(5000)
 *     println("Done")
 * }
 *
 * The coroutine is tied to the LifecycleOwner.
 *
 * When the lifecycle is destroyed:
 *
 * Activity/Fragment destroyed
 *         ↓
 * lifecycleScope cancelled
 *         ↓
 * child coroutines cancelled
 *
 * The Fragment can remain alive while its View is destroyed.
 *
 * For example:
 *
 * Fragment created
 *       ↓
 * View created
 *       ↓
 * View destroyed
 *       ↓
 * Fragment still exists
 *       ↓
 * View created again
 *
 * Therefore, blindly doing:
 *
 * lifecycleScope.launch {
 *     ...
 * }
 *
 * can sometimes have a lifecycle longer than the Fragment's current View.
 * For UI collection work, you often want: viewLifecycleOwner.lifecycleScope
 *  * --------------------------------------------------------------------------------------------------------------
 * repeatOnLifecycle
 *
 * Suppose your ViewModel exposes:
 *
 * val users: StateFlow<List<User>>
 *
 * You want the UI to collect it only while the screen is visible.
 *viewLifecycleOwner.lifecycleScope.launch {
 *     viewLifecycleOwner.repeatOnLifecycle(
 *         Lifecycle.State.STARTED
 *     ) {
 *         viewModel.users.collect { users ->
 *             // update UI
 *         }
 *     }
 * }
 * The outer coroutine remains tied to the lifecycle,
 * while the collection block is started/stopped according to the lifecycle state.
 */

class UserViewModel: ViewModel(){

    fun loadUsers(){
        viewModelScope.launch {
            withContext(Dispatchers.IO){
                //repo work
            }
        }
    }
}