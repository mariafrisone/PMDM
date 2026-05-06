package com.example.appevcontinua

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.net.Uri
import android.view.View
import android.widget.HorizontalScrollView
import android.widget.MediaController
import android.widget.TextView
import android.widget.Toast
import android.widget.VideoView
import androidx.core.content.ContextCompat

class DetalleViajes : AppCompatActivity (){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_viaje)

        val btnVolver: Button = findViewById (R.id.btnVolver)
        val tvTitulo: TextView = findViewById (R.id.tvTitulo)
        val tvUbicacion: TextView = findViewById (R.id.tvUbicación)
        val tvFecha: TextView = findViewById (R.id.tvFecha)
        val tvDescripcion: TextView = findViewById (R.id.tvDescripción)

        val btnFotos: Button = findViewById (R.id.btnFotos)
        val btnVideos: Button = findViewById (R.id.btnVideos)
        val btnAudios: Button = findViewById (R.id.btnAudios)

        val scrollImagenes: HorizontalScrollView = findViewById (R.id.scrollImagenes)
        val reproductor: VideoView = findViewById (R.id.reproductorVideo)

        val btnInicio: LinearLayout = findViewById (R.id.btnInicio)
        val btnNuevo: LinearLayout = findViewById (R.id.btnNuevo)
        val btnPerfil: LinearLayout = findViewById (R.id.btnPerfil)

        tvTitulo.text = intent.getStringExtra("Titulo") ?: "Aventura en la Montaña"
        tvUbicacion.text = intent.getStringExtra("Ubicacion") ?: "📍 Cordillera de los Andes"
        tvFecha.text = intent.getStringExtra("Fecha") ?: "📅 15 de Abril, 2026"
        tvDescripcion.text = intent.getStringExtra("Descripcion") ?: "Descripción no disponible"


        btnVolver.setOnClickListener {
            finish()
        }
        //Pestaña fotos (activada por defecto)
        btnFotos.setOnClickListener {
            btnFotos.backgroundTintList = ContextCompat.getColorStateList(this, android.R.color.white)
            btnFotos.setTextColor(0xFF111827.toInt())

            btnVideos.backgroundTintList = ContextCompat.getColorStateList(this, android.R.color.darker_gray)
            btnVideos.setTextColor(0xFF374151.toInt())

            scrollImagenes.visibility = View.VISIBLE
            reproductor.visibility = View.GONE

            if (reproductor.isPlaying){
                reproductor.pause()
            }
        }
        //Pestaña videos (abre el reproductor externo de forma segura)
        btnVideos.setOnClickListener {
            btnVideos.backgroundTintList = ContextCompat.getColorStateList(this, android.R.color.white)
            btnVideos.setTextColor(0xFF111827.toInt())

            btnFotos.backgroundTintList = ContextCompat.getColorStateList(this, android.R.color.darker_gray)
            btnFotos.setTextColor(0xFF374151.toInt())

            scrollImagenes.visibility = View.GONE
            reproductor.visibility = View.VISIBLE

            try {
                val videoPath = "android.resource://$packageName/${R.raw.video_montana}"
                val uri = Uri.parse(videoPath)

                reproductor.setVideoURI(uri)

                val controles = MediaController(this)
                controles.setAnchorView(reproductor)
                reproductor.setMediaController(controles)

                reproductor.setOnPreparedListener {mp ->
                    mp.setVideoScalingMode(android.media.MediaPlayer.VIDEO_SCALING_MODE_SCALE_TO_FIT)
                    reproductor.start()
                }
                reproductor.setOnErrorListener { _, _, _ ->
                    Toast.makeText(this, "Error al reproducir el video.", Toast.LENGTH_SHORT).show()
                    true
                }
            }catch (e: Exception){
                Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }

        //Botón de audio para mantener la interfaz completa
        btnAudios.setOnClickListener {
            Toast.makeText(this, "Sección de audio no disponible", Toast.LENGTH_SHORT).show()
        }

        btnInicio.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
        btnNuevo.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
        btnPerfil.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}