package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override protected fun onCreate( savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(R.layout.home_layout)
     // 3. מוצא את ה-Button לפי id
        val email : EditText = findViewById(R.id.input_username)
        val password : EditText = findViewById(R.id.input_email)
        val login : Button = findViewById(R.id.login)
        val sign : Button = findViewById(R.id.sign_up)
        login.setOnClickListener{
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
        sign.setOnClickListener{
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

       Log.d("Lifecycle", "onCreate() called")
    }




}