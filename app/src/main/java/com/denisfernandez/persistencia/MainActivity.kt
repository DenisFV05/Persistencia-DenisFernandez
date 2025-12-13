package com.denisfernandez.persistencia

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.io.OutputStreamWriter

class MainActivity : AppCompatActivity() {

    private lateinit var nombreEditText: EditText
    private lateinit var apellidosEditText: EditText
    private lateinit var telefonoEditText: EditText
    private lateinit var emailEditText: EditText
    private lateinit var guardarButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        nombreEditText = findViewById(R.id.etNombre)
        apellidosEditText = findViewById(R.id.etApellidos)
        telefonoEditText = findViewById(R.id.etTelefono)
        emailEditText = findViewById(R.id.etEmail)
        guardarButton = findViewById(R.id.btnGuardar)

        guardarButton.setOnClickListener {
            guardarContacto()
        }
    }

    private fun guardarContacto() {
        val nombre = nombreEditText.text.toString()
        val apellidos = apellidosEditText.text.toString()
        val telefono = telefonoEditText.text.toString()
        val email = emailEditText.text.toString()

        val lineaContacto = "$nombre;$apellidos;$telefono;$email\n"

        try {
            val outputStreamWriter = OutputStreamWriter(openFileOutput("contactos.txt", Context.MODE_APPEND))
            outputStreamWriter.write(lineaContacto)
            outputStreamWriter.close()
            Toast.makeText(this, "Contacto guardado correctamente", Toast.LENGTH_SHORT).show()

            // Limpiar campos
            nombreEditText.text.clear()
            apellidosEditText.text.clear()
            telefonoEditText.text.clear()
            emailEditText.text.clear()

        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "Error al guardar contacto: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }
}
