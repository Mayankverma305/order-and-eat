package com.example.orderandeat

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Login_Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)
        val login_btn = findViewById<Button>(R.id.login_btn)
        login_btn.setOnClickListener {
            val intent = Intent(this,SigninActivity::class.java)
            startActivity(intent)
        }

        val donthave_account = findViewById<TextView>(R.id.donthaveaccount)
        donthave_account.setOnClickListener{
            val intent =Intent(this,SigninActivity::class.java)
            startActivity(intent)
        }
        val Google_btn = findViewById<Button>(R.id.Google_btn)
        Google_btn.setOnClickListener {
            val intent =Intent(this,recyicler::class.java)
            startActivity(intent)
        }


    }
}
