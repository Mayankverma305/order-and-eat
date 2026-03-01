package com.example.orderandeat

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Start : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_start)

        val next_btn = findViewById<Button>(R.id.next_btn)
        next_btn.setOnClickListener{

            val intent = Intent(this,Login_Activity::class.java)
            startActivity(intent)
        }
    }
}