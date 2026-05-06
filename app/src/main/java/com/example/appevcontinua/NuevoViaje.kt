package com.example.appevcontinua

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class NuevoViaje : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_nuevo_viaje)

        val etTitulo: EditText = findViewById (R.id.etTitulo)
        val etUbicacion: EditText = findViewById (R.id.etUbicacion)
        val etFecha: EditText = findViewById (R.id.etFecha)
        val etDescripcion: EditText = findViewById (R.id.etDescripcion)
        val btnGuardar: Button = findViewById (R.id.btnGuardar)

        val layoutAdjuntarArchivos: LinearLayout = findViewById (R.id.layoutAdjuntarArchivos)

        val btnInicio: LinearLayout = findViewById (R.id.btnInicio)
        val btnViajes: LinearLayout = findViewById (R.id.btnViajes)
        val btnPerfil: LinearLayout = findViewById (R.id.btnPerfil)

        btnGuardar.setOnClickListener {
            val titulo = etTitulo.text.toString()
            val ubicacion = etUbicacion.text.toString()

            if (titulo.isNotEmpty() && ubicacion.isNotEmpty()){
                Toast.makeText(this, "Viaje guardado correctamente", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }else{
                Toast.makeText(this, "Por favor completa el título y la ubicación", Toast.LENGTH_SHORT).show()
            }
        }
        btnInicio.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
        btnViajes.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
        btnPerfil.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}