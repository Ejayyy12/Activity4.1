package com.example.myapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.myapp.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val et = findViewById<EditText>(R.id.etNumber)
        val btn = findViewById<Button>(R.id.btnGo)

        btn.setOnClickListener {
            val n = et.text.toString().toIntOrNull() ?: 0
            val i = Intent(this, ListActivity::class.java).apply {
                putExtra(ListActivity.EXTRA_COUNT, n)
            }
            startActivity(i)
        }
    }
}