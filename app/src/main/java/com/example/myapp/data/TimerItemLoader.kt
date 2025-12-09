package com.example.myapp.data

import android.os.Handler
import android.os.Looper

/**
 * Timer-based loader that emits one item every delayMs milliseconds on the main thread.
 * Uses Handler to post results to main Looper.
 */
class TimerItemLoader(private val delayMs: Long = 1000L) : ItemLoader {
    private val handler = Handler(Looper.getMainLooper())

    override fun loadItems(count: Int, onItem: (ItemModel) -> Unit, onComplete: () -> Unit) {
        // schedule each item with incremental delay
        for (i in 1..count) {
            val delay = i * delayMs
            val index = i
            handler.postDelayed({
                onItem(ItemModel("Item $index"))
                if (index == count) onComplete()
            }, delay)
        }
        // if count is 0, call onComplete immediately
        if (count == 0) handler.post { onComplete() }
    }
}
