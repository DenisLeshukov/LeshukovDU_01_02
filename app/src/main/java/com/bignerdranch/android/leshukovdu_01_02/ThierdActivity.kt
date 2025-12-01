package com.bignerdranch.android.leshukovdu_01_02

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageView

class ThierdActivity : AppCompatActivity() {
    private lateinit var resultName: EditText
    private lateinit var resultValue: EditText
    private lateinit var img: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_thierd)

        resultName = findViewById(R.id.result_name)
        resultValue = findViewById(R.id.result_value)
        img = findViewById(R.id.img_third)
        val image = intent.getIntExtra("converticoimage",0)

       val index_img = when(image){
           0->R.drawable.choose1
           1->R.drawable.choose2
           else->R.drawable.choose1
       }
        img.setImageResource(index_img)

        val result = intent.getStringExtra("RESULT")
        if (result != null) {
            val parts = result.split(", ")
            resultName.setText(parts[0])
            resultValue.setText(parts[1])
        }
    }

    fun goFirst(view: View)
    {
        var intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
    }
}