package com.example.myapp.data


class FastItemLoader : ItemLoader {
    override fun loadItems(count: Int, onItem: (ItemModel) -> Unit, onComplete: () -> Unit) {
        for (i in 1..count) {
            onItem(ItemModel("Item $i"))
        }
        onComplete()
    }
}