package com.example.myapp

import android.content.Context

class TextProvider(private val context: Context) {

    // Title for ListActivity header
    fun titleForList(count: Int): String {
        return if (count <= 0) "No items requested" else "Generating $count items"
    }

    // Detail text for DetailActivity
    fun detailText(itemText: String): String {
        return "You clicked $itemText"
    }
}