package com.example.dicerollerrr

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AboutMeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        findViewById<Button>(R.id.btn_done).setOnClickListener {
            addNickname(it)
        }

        enableEdgeToEdge()
        setContentView(R.layout.activity_about_me)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun addNickname(view: View) {
        val editText = findViewById<EditText>(R.id.et_Nickname)
        val nickname = findViewById<TextView>(R.id.textView2)

        nickname.text = editText.text
        editText.visibility = View.GONE
        view.visibility = View.GONE

        nickname.visibility = View.VISIBLE
    }
}