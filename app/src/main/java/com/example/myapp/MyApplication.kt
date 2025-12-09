package com.example.myapp

import android.app.Application
import com.example.myapp.data.TimerItemLoader

class MyApplication : Application() {
    lateinit var itemLoader: com.example.myapp.data.ItemLoader
    lateinit var textProvider: TextProvider

    override fun onCreate() {
        super.onCreate()
        // default loader (timer based)
        itemLoader = TimerItemLoader()
        textProvider = TextProvider(this)
    }
}