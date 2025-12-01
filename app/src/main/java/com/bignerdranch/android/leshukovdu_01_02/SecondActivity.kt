package com.bignerdranch.android.leshukovdu_01_02

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import androidx.appcompat.app.AlertDialog

class SecondActivity : AppCompatActivity() {
    lateinit var spin: Spinner
    private lateinit var mydata: EditText
    private lateinit var img: ImageView
    private lateinit var img_thrd: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)
        img = findViewById(R.id.figure_image)
        mydata=findViewById(R.id.dann)
        spin = findViewById<Spinner>(R.id.sp)



        val adapter= ArrayAdapter.createFromResource(
            this,
            R.array.names,
            android.R.layout.simple_spinner_item
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spin.adapter = adapter

        spin.onItemSelectedListener = object:AdapterView.OnItemSelectedListener{
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
               img.setImageResource(
                   when(position){
                       0->R.drawable.choose2
                       1->R.drawable.choose1
                       else-> R.drawable.choose2
                   }
               )
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {

            }
        }

    }

    fun calculate(view: View) {
        val selectedFigure = spin.selectedItem.toString()
        val inputText = mydata.text.toString().trim()

        if (inputText.isEmpty()) {
            AlertDialog.Builder(this)
                .setTitle("Ошибка")
                .setMessage("Введите данные")
                .setPositiveButton("OK", null)
                .show()
            return
        }
        try {
            val result = when (selectedFigure) {
                "Круг" -> {
                    img.setImageResource(R.drawable.choose1)
                    val p = inputText.toDouble()

                    val r = p / (2 * Math.PI)
                    "Круг, R = %.2f".format(r)


                }

                "Треугольник" -> {
                    img.setImageResource(R.drawable.choose2)
                    val parts = inputText.split(" ")
                    if (parts.size != 2) {
                        AlertDialog.Builder(this)
                            .setTitle("Ошибка")
                            .setMessage("Введите данные через пробел")
                            .setPositiveButton("OK", null)
                            .show()
                        return
                    }

                    val a = parts[0].toDouble()
                    val b = parts[1].toDouble()

                    val p = 2 * a + b
                    "Треугольник, p = %.2f".format(p)
                }

                else -> return
            }






            val selected = spin.selectedItemPosition;
            val intent = Intent(this, ThierdActivity::class.java)
            intent.putExtra("converticoimage", selected)
            intent.putExtra("RESULT", result)
            startActivity(intent)





        } catch (e: Exception) {
            AlertDialog.Builder(this)
                .setTitle("Ошибка")
                .setMessage(e.message ?: "Некорректные данные")
                .setPositiveButton("OK", null)
                .show()
        }
    }

}