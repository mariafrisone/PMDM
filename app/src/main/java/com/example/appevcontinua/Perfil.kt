package com.example.appevcontinua

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Switch
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.MainScope

class Perfil : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil)

        val btnCerrarSesion: Button = findViewById (R.id.btnCerrarSesión)
        val btnSwitch: Switch = findViewById (R.id.switchNotif)
        val btnPrivacidad: Switch = findViewById (R.id.switchPrivacidad)

        val btnInicio: LinearLayout = findViewById (R.id.btnInicio)
        val btnNuevo: LinearLayout = findViewById (R.id.btnNuevo)
        val btnViajes: LinearLayout = findViewById (R.id.btnViajes)

        btnSwitch.setOnCheckedChangeListener { _, isChecked ->
            val estado = if (isChecked) "activadas" else "desactivadas"
            Toast.makeText(this, "Notificaciones $estado", Toast.LENGTH_SHORT).show()
        }
        btnPrivacidad.setOnCheckedChangeListener { _, isChecked ->
            val estado = if(isChecked) "activado" else "desactivado"
            Toast.makeText(this, "Modo Privado $estado", Toast.LENGTH_SHORT).show()
        }

        btnCerrarSesion.setOnClickListener {
            Toast.makeText(this, "Cerrando sesión...", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
        }
        btnInicio.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
        btnNuevo.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
        btnViajes.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}