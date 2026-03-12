package com.example.myapplication

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.widget.Toolbar

class MainActivity : AppCompatActivity() {

    lateinit var editTextMensaje: EditText
    lateinit var textResultado: TextView
    lateinit var btnEnviar: Button

    private val launcher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->

            if (result.resultCode == Activity.RESULT_OK) {
                val estado = result.data?.getStringExtra("estado")
                textResultado.text = "Estado: $estado"
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        editTextMensaje = findViewById(R.id.editTextMensaje)
        textResultado = findViewById(R.id.textResultado)
        btnEnviar = findViewById(R.id.btnEnviar)

        btnEnviar.setOnClickListener {

            val mensaje = editTextMensaje.text.toString()

            val intent = Intent(this, Activity2::class.java)
            intent.putExtra("mensaje", mensaje)

            launcher.launch(intent)
        }
    }
}