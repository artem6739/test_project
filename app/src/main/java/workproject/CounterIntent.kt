package workproject

sealed class CounterIntent {
    object Increment : CounterIntent()
    object Decrement : CounterIntent()
}