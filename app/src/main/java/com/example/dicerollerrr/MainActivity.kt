package com.example.dicerollerrr

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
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
    lateinit var diceImage: ImageView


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
        diceImage = findViewById(R.id.Img_dice)
        val rollBtn : Button = findViewById(R.id.roll_btn)


        rollBtn.setOnClickListener {
            //rollDice()
            val intent = Intent(this, AboutMeActivity::class.java)
            startActivity(intent)
        }




    }

    private fun rollDice(): Int {


        val randomInt = Random.nextInt(1, 7)

        val drawableRes = when (randomInt){
            1 -> R.drawable.dice_1
            2 -> R.drawable.dice_2
            3 -> R.drawable.dice_3
            4 -> R.drawable.dice_4
            5 -> R.drawable.dice_5
            else -> R.drawable.dice_6
        }
        diceImage.setImageResource(drawableRes)


        return randomInt





    }

}


