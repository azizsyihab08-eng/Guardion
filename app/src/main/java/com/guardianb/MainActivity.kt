package com.guardianb

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tv = TextView(this)
        tv.text = "GUARDIAN B\n\nAI 1: Detect Bangun - Camera + ML Kit\nAI 2: Detect Sexual Content - NSFW Model\n\n30 min Insta = BELAJAR WOI\n10PM-7AM = TIDUR WOI"
        tv.textSize = 20f
        tv.setPadding(40, 100, 40, 40)
        setContentView(tv)
    }
}
