package com.example.userinterface

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.userinterface.ui.theme.UserInterfaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val timeInput = findViewById<EditText>(R.id.editText)
        val resultText = findViewById<TextView>(R.id.txtView)
        val checkButton = findViewById<Button>(R.id.button)
        val resetButton = findViewById<Button>(R.id.btnReset)

        checkButton.setOnClickListener {
            val time = timeInput.text.toString().uppercase()

            if (time == "04:00AM") {
                resultText.text = "Fitness bunny time "
            } else if (time == "06:00AM") {
                resultText.text = "Send a good morning text to family and friends"
            } else if (time == "07:00AM") {
                resultText.text = "Wish Sindy a happy birthday"
            } else if (time == "09:00aAM") {
                resultText.text = "Fight for equality in the workplace"
            } else if (time == "11:00AM") {
                resultText.text = "Do charity work at the homeless shelter"
            } else if (time == "16:00PM") {
                resultText.text = "Join the netball team at school"
            } else if (time == "16:30PM") {
                resultText.text = "Prepar for Cindy's birthday party"
            } else if (time == "19:00PM") {
                resultText.text = "Dinner at mom's"
            } else if (time == "21:00PM") {
                resultText.text = "Send a good nigth text to family and friends"
            }

        }
        resetButton.setOnClickListener {
            timeInput.text.clear()
            resultText.text = "Spark social interactions for the time inputted"
        }


    }

            



    }


