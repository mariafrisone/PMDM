package com.example.appevcontinua

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val tarjetaAventura: LinearLayout = findViewById (R.id.tarjetaAventura)

        val btnInicio: LinearLayout = findViewById (R.id.btnInicio)
        val btnNuevo: LinearLayout = findViewById (R.id.btnNuevo)
        val btnViajes: LinearLayout = findViewById (R.id.btnViajes)
        val btnPerfil: LinearLayout = findViewById (R.id.btnPerfil)

        tarjetaAventura.setOnClickListener{
            val intent = Intent(this, DetalleViajes::class.java)

            intent.putExtra("Titulo", "Aventura en la Montaña")
            intent.putExtra("Lugar", "Cordillera de los Andes")
            intent.putExtra("Fecha", "15 de Abril de 2026")
            intent.putExtra("Descripcion", "Un viaje increíble por las montañas más altas de Sudamérica. Exploramos senderos escondidos, acampamos bajo las estrellas y disfrutamos de vistas espectaculares.")
            startActivity(intent)
        }
        btnNuevo.setOnClickListener {
            val intent = Intent(this, NuevoViaje::class.java)
            startActivity(intent)
        }
        btnPerfil.setOnClickListener {
            val intent = Intent(this, Perfil::class.java)
            startActivity(intent)
        }
    }
}