package com.example.miperfil

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class PerfilActivity : AppCompatActivity() {

    private lateinit var tvResumen: TextView
    private lateinit var btnNuevoPerfil: Button
    private lateinit var btnRegresarInicio: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil)

        tvResumen = findViewById(R.id.tvResumen)
        btnNuevoPerfil = findViewById(R.id.btnNuevoPerfil)
        btnRegresarInicio = findViewById(R.id.btnRegresarInicio)

        val nombres = intent.getStringExtra("NOMBRES") ?: ""
        val correo = intent.getStringExtra("CORREO") ?: ""
        val telefono = intent.getStringExtra("TELEFONO") ?: ""
        val fecha = intent.getStringExtra("FECHA") ?: ""
        val direccion = intent.getStringExtra("DIRECCION") ?: ""
        val estadoFoto = intent.getStringExtra("ESTADO_FOTO") ?: ""

        tvResumen.text = """
            Nombres: $nombres
            Correo: $correo
            Teléfono: $telefono
            Fecha de nacimiento: $fecha
            Dirección: $direccion
            Foto: $estadoFoto
        """.trimIndent()

        btnNuevoPerfil.setOnClickListener {
            val intent = Intent(this, RegistroActivity::class.java)
            startActivity(intent)
            finish()
        }

        btnRegresarInicio.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}