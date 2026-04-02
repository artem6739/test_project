package workproject

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class CounterViewModel : ViewModel() {

    private val _state = MutableStateFlow(CounterState())
    val state: StateFlow<CounterState> = _state

    fun onIntent(intent: CounterIntent) {
        when (intent) {
            is CounterIntent.Increment -> {
                _state.update { current ->
                    current.copy(count = current.count + 1)
                }
            }

            is CounterIntent.Decrement -> {
                _state.update { current ->
                    current.copy(count = current.count - 1)
                }
            }
        }
    }
}