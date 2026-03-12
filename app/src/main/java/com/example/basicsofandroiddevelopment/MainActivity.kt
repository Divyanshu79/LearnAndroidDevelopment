package com.example.basicsofandroiddevelopment

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val btn1 : Button= findViewById<Button>(R.id.btn1)
        val btn2 : Button= findViewById<Button>(R.id.btn2)
        val layout: ConstraintLayout = findViewById<ConstraintLayout>(R.id.main)

        btn1.setOnClickListener {
            layout.setBackgroundResource(R.color.black)
        }

        btn2.setOnClickListener {
            layout.setBackgroundResource(R.color.white)
        }

    }
}