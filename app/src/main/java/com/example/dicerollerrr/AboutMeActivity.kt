package com.example.dicerollerrr

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import com.example.dicerollerrr.databinding.ActivityAboutMeBinding

class AboutMeActivity : AppCompatActivity() {
    private lateinit var binding : ActivityAboutMeBinding

    private val myName: MyName = MyName("Aleks Haecky","")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this,R.layout.activity_about_me)
        binding.myName = myName
//replacing findviewbyid with Data binding for better performance
//        findViewById<Button>(R.id.btn_done).setOnClickListener {
//            addNickname(it)
//        }

        //used databinding to enhance the performance
        binding.btnDone.setOnClickListener {
            addNickname(it)
        }

        enableEdgeToEdge()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun addNickname(view: View) {
        //replacing with databinding
//        val editText = findViewById<EditText>(R.id.et_Nickname)
//        val nickname = findViewById<TextView>(R.id.textView2)
//
//        nickname.text = editText.text
//        editText.visibility = View.GONE
//        view.visibility = View.GONE
//
//        nickname.visibility = View.VISIBLE

        binding.apply {

            myName.nickname = etNickname.text.toString()
            invalidateAll()
            etNickname.visibility = View.GONE
            view.visibility = View.GONE
            nickname.visibility = View.VISIBLE

        }
    }
}