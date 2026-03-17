package com.example.arrays

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
//        setContentView(R.layout.activity_main)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
        val btnStudents = findViewById<Button>(R.id.btnStudents)
        val textStudents = findViewById<TextView>(R.id.textStudents)

        btnStudents.setOnClickListener {
            val students = arrayOf("Ali", "Sara", "Ahmed", "Fatima", "Usman")
            var list = ""

            for(name in students) {
                list +="$name\n"
            }
            textStudents.text = list
        }

        }

}