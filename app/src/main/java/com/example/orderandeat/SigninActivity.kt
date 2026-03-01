package com.example.orderandeat

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SigninActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_signin)
        val create_account_btn = findViewById<Button>(R.id.create_account_btn)
        create_account_btn.setOnClickListener {
            val intent =Intent(this,Login_Activity::class.java)
            startActivity(intent)
        }
        val alredy_have_id = findViewById<TextView>(R.id.alredy_have_id)
        alredy_have_id.setOnClickListener{
            val intent =Intent(this,Login_Activity::class.java)
            startActivity(intent)
        }

    }
}