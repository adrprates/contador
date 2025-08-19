package com.iftm.contador

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var btnDiminuir: Button
    private lateinit var btnAumentar: Button
    private lateinit var editNumero: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnDiminuir = findViewById(R.id.button)
        btnAumentar = findViewById(R.id.button2)
        editNumero = findViewById(R.id.editTextNumber)

        btnDiminuir.isEnabled = false

        btnAumentar.setOnClickListener {
            var valor = editNumero.text.toString().toInt()
            valor++
            editNumero.setText(valor.toString())

            if (valor > 0) {
                btnDiminuir.isEnabled = true
            }
        }

        btnDiminuir.setOnClickListener {
            var valor = editNumero.text.toString().toInt()
            if (valor > 0) {
                valor--
                editNumero.setText(valor.toString())
            }

            if (valor == 0) {
                btnDiminuir.isEnabled = false
            }
        }
    }
}