package com.example.dicerollerrr

import android.annotation.SuppressLint
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.w3c.dom.Text
import kotlin.random.Random
import kotlin.random.nextInt
import kotlin.toString

class MainActivity : AppCompatActivity() {
    @SuppressLint("WrongViewCast")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets



        }
        val rollBtn : Button = findViewById(R.id.roll_btn)


        rollBtn.setOnClickListener {
            rollDice()
        }




    }

    private fun rollDice(): Int {
        val textRand : TextView = findViewById(R.id.txt_rndnum)

        val randomInt = Random.nextInt(1, 7)
        val randomColor = Color.rgb(
            Random.nextInt(256), // R (0-255)
            Random.nextInt(256), // G (0-255)
            Random.nextInt(256)
        )
        textRand.setTextColor(randomColor)
        val newSize = 24f + (randomInt * 4)
        textRand.textSize = newSize
        textRand.text = randomInt.toString()


        return randomInt





    }

}


