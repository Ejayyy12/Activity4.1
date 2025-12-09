package com.example.myapp.ui

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.myapp.MyApplication
import com.example.myapp.R

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val itemText = intent.getStringExtra(ListActivity.EXTRA_ITEM_TEXT) ?: "(no item)"
        val app = application as MyApplication

        val tv = findViewById<TextView>(R.id.tvDetail)
        tv.text = app.textProvider.detailText(itemText)
    }
}