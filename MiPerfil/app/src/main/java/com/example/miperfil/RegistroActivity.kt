package com.example.miperfil

import android.Manifest
import android.app.AlertDialog
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.text.InputFilter
import android.util.Log
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import java.text.SimpleDateFormat
import java.util.Locale

class RegistroActivity : AppCompatActivity() {

    private val TAG = "MiPerfil-Permisos"

    private lateinit var etNombres: EditText
    private lateinit var etCorreo: EditText
    private lateinit var etTelefono: EditText
    private lateinit var etFecha: EditText
    private lateinit var etDireccion: EditText
    private lateinit var btnTomarFoto: Button
    private lateinit var tvEstadoCamara: TextView
    private lateinit var btnGuardar: Button

    private var permisoCamaraConcedido = false

    private val regexNombre = Regex("^[A-Za-zÁÉÍÓÚÑÜáéíóúñü ]+$")

    private val solicitarPermisoCamara = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { concedido ->
        permisoCamaraConcedido = concedido
        if (concedido) {
            tvEstadoCamara.text = getString(R.string.permiso_camara_concedido)
            Log.i(TAG, "Permiso CAMERA otorgado por el usuario")
        } else {
            tvEstadoCamara.text = getString(R.string.permiso_camara_denegado)
            Log.i(TAG, "Permiso CAMERA denegado por el usuario")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        etNombres = findViewById(R.id.etNombres)
        etCorreo = findViewById(R.id.etCorreo)
        etTelefono = findViewById(R.id.etTelefono)
        etFecha = findViewById(R.id.etFecha)
        etDireccion = findViewById(R.id.etDireccion)
        btnTomarFoto = findViewById(R.id.btnTomarFoto)
        tvEstadoCamara = findViewById(R.id.tvEstadoCamara)
        btnGuardar = findViewById(R.id.btnGuardar)

        // Bloquea números y signos especiales mientras se escribe el nombre
        etNombres.filters = arrayOf(InputFilter { source, _, _, _, _, _ ->
            if (regexNombre.matches(source) || source.isEmpty()) source else ""
        })

        comprobarEstadoPermisoInicial()

        btnTomarFoto.setOnClickListener {
            solicitarPermisoCamaraSiEsNecesario()
        }

        btnGuardar.setOnClickListener {
            validarYGuardar()
        }
    }

    private fun comprobarEstadoPermisoInicial() {
        val estadoPermiso = ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
        if (estadoPermiso == PackageManager.PERMISSION_GRANTED) {
            permisoCamaraConcedido = true
            tvEstadoCamara.text = getString(R.string.permiso_camara_concedido)
            Log.i(TAG, "CAMERA: permiso ya estaba OTORGADO")
        } else {
            permisoCamaraConcedido = false
            tvEstadoCamara.text = ""
            Log.i(TAG, "CAMERA: permiso NO otorgado (pendiente de solicitar)")
        }
    }

    private fun solicitarPermisoCamaraSiEsNecesario() {
        val estadoPermiso = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.CAMERA
        )

        if (estadoPermiso == PackageManager.PERMISSION_GRANTED) {
            permisoCamaraConcedido = true
            tvEstadoCamara.text = getString(R.string.permiso_camara_concedido)
            Log.i(TAG, "CAMERA: permiso ya OTORGADO, no se vuelve a solicitar")
            return
        }

        if (ActivityCompat.shouldShowRequestPermissionRationale(this, Manifest.permission.CAMERA)) {
            AlertDialog.Builder(this)
                .setTitle("Permiso requerido")
                .setMessage(getString(R.string.permiso_camara_requerido))
                .setPositiveButton("OK") { _, _ ->
                    solicitarPermisoCamara.launch(Manifest.permission.CAMERA)
                }
                .setNegativeButton("Cancelar", null)
                .show()
        } else {
            solicitarPermisoCamara.launch(Manifest.permission.CAMERA)
        }
    }

    private fun validarYGuardar() {
        etNombres.error = null
        etCorreo.error = null
        etTelefono.error = null
        etFecha.error = null
        etDireccion.error = null

        val nombres = etNombres.text.toString().trim()
        val correo = etCorreo.text.toString().trim()
        val telefono = etTelefono.text.toString().trim()
        val fecha = etFecha.text.toString().trim()
        val direccion = etDireccion.text.toString().trim()

        var esValido = true

        if (nombres.isEmpty()) {
            etNombres.error = getString(R.string.error_campo_obligatorio)
            esValido = false
        }
        if (correo.isEmpty()) {
            etCorreo.error = getString(R.string.error_campo_obligatorio)
            esValido = false
        }
        if (telefono.isEmpty()) {
            etTelefono.error = getString(R.string.error_campo_obligatorio)
            esValido = false
        }
        if (fecha.isEmpty()) {
            etFecha.error = getString(R.string.error_campo_obligatorio)
            esValido = false
        }
        if (direccion.isEmpty()) {
            etDireccion.error = getString(R.string.error_campo_obligatorio)
            esValido = false
        }

        if (!esValido) {
            mostrarToast(getString(R.string.error_campos_vacios))
            return
        }

        if (!regexNombre.matches(nombres)) {
            etNombres.error = getString(R.string.error_nombre)
            mostrarToast(getString(R.string.error_nombre))
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etCorreo.error = getString(R.string.error_correo)
            mostrarToast(getString(R.string.error_correo))
            return
        }

        if (!telefono.matches(Regex("^[0-9]{8,15}$"))) {
            etTelefono.error = getString(R.string.error_telefono)
            mostrarToast(getString(R.string.error_telefono))
            return
        }

        val formatoFecha = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        formatoFecha.isLenient = false
        try {
            formatoFecha.parse(fecha)
        } catch (e: Exception) {
            etFecha.error = getString(R.string.error_fecha)
            mostrarToast(getString(R.string.error_fecha))
            return
        }

        val estadoFoto = if (permisoCamaraConcedido)
            getString(R.string.permiso_camara_concedido)
        else
            getString(R.string.permiso_camara_denegado)

        val intent = Intent(this, PerfilActivity::class.java).apply {
            putExtra("NOMBRES", nombres)
            putExtra("CORREO", correo)
            putExtra("TELEFONO", telefono)
            putExtra("FECHA", fecha)
            putExtra("DIRECCION", direccion)
            putExtra("ESTADO_FOTO", estadoFoto)
        }
        startActivity(intent)
        finish()
    }

    private fun mostrarToast(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }
}