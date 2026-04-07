package com.example.mascotaapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etEdad = findViewById<EditText>(R.id.etEdad)
        val etTipo = findViewById<EditText>(R.id.etTipo)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        btnGuardar.setOnClickListener {

            val nombre = etNombre.text.toString()
            val edadTexto = etEdad.text.toString()
            val tipo = etTipo.text.toString()

            // 🔹 Validación
            if (nombre.isEmpty() || edadTexto.isEmpty() || tipo.isEmpty()) {
                tvResultado.text = "Todos los campos son obligatorios"
                return@setOnClickListener
            }

            val edad = edadTexto.toIntOrNull()

            if (edad == null) {
                tvResultado.text = "Edad inválida"
                return@setOnClickListener
            }

            // 🔹 Crear objeto
            val mascota = Mascota(nombre, edad, tipo)

            // 🔹 Mostrar info
            tvResultado.text = mascota.mostrarInfo()
        }
    }
}