package com.example.myapp.data

interface ItemLoader {
    fun loadItems(count: Int, onItem: (ItemModel) -> Unit, onComplete: () -> Unit)
}
