package com.example.wydajnosc

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTextSztuki = findViewById<EditText>(R.id.editTextSztuki)
        val editTextRGB = findViewById<EditText>(R.id.editTextRGB)
        val editTextCzas = findViewById<EditText>(R.id.editTextCzas)
        val buttonOblicz = findViewById<Button>(R.id.buttonOblicz)
        val textViewWynik = findViewById<TextView>(R.id.textViewWynik)

        buttonOblicz.setOnClickListener {
            val sztuki = editTextSztuki.text.toString().toDoubleOrNull()
            val rgb = editTextRGB.text.toString().toDoubleOrNull()
            val czas = editTextCzas.text.toString().toDoubleOrNull()

            if (sztuki != null && rgb != null && czas != null && czas != 0.0) {
                val t1 = rgb / 1000
                val tNorma = sztuki * t1
                val wydajnosc = (tNorma / czas) * 100
                textViewWynik.text = "Wydajność: %.2f %%".format(wydajnosc)
            } else {
                textViewWynik.text = "Proszę wprowadzić poprawne wartości!"
            }
        }
    }
}
