package com.example.firstkotlinapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button //Import button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)// Default layout

        //To do here...Start here.
        val num1 = findViewById<EditText>(R.id.num1)
        val num2 = findViewById<EditText>(R.id.num2)

        val add = findViewById<Button>(R.id.btnAdd)
        val subtract = findViewById<Button>(R.id.btnSubtract)
        val multiply = findViewById<Button>(R.id.btnMultiply)
        val divide = findViewById<Button>(R.id.btnDivide)

        val result = findViewById<TextView>(R.id.result)

        add.setOnClickListener {
            //Explain Double and Int and show results.
            val n1 = num1.text.toString().toDouble()
            val n2 = num2.text.toString().toDouble()

            result.text = "Result: ${n1 + n2}"
        }

        subtract.setOnClickListener {
            val n1 = num1.text.toString().toDouble()
            val n2 = num2.text.toString().toDouble()
            result.text = "Result: ${n1 - n2}"
        }

        multiply.setOnClickListener {
            val n1 = num1.text.toString().toDouble()
            val n2 = num2.text.toString().toDouble()
            result.text = "Result: ${n1 * n2}"
        }

        divide.setOnClickListener {
            val n1 = num1.text.toString().toDouble()
            val n2 = num2.text.toString().toDouble()

            if (n2 != 0.0) {
                result.text = "Result: ${n1 / n2}"
            } else {
                result.text = "Cannot divide by zero"
            }

        }
    }
}