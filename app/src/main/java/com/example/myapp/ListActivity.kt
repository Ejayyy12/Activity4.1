package com.example.myapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapp.MyApplication
import com.example.myapp.R
import com.example.myapp.data.ItemModel

class ListActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_COUNT = "extra_count"
        const val EXTRA_ITEM_TEXT = "extra_item_text"
    }

    private lateinit var adapter: ItemsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        val count = intent?.getIntExtra(EXTRA_COUNT, 0) ?: 0
        val app = application as MyApplication

        val tvTitle = findViewById<TextView>(R.id.tvTitle)
        tvTitle.text = app.textProvider.titleForList(count)

        adapter = ItemsAdapter(mutableListOf()) { item ->
            val i = Intent(this, DetailActivity::class.java).apply {
                putExtra(EXTRA_ITEM_TEXT, item.text)
            }
            startActivity(i)
        }

        val recycler = findViewById<RecyclerView>(R.id.recycler)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        // load items asynchronously (TimerItemLoader will emit items every second by default)
        app.itemLoader.loadItems(count,
            onItem = { model -> runOnUiThread { adapter.add(model) } },
            onComplete = { /* optional completion handling */ }
        )
    }
}