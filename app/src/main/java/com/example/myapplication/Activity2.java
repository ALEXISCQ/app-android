package com.example.myapplication;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class Activity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity2);

        Toolbar toolbar = findViewById(R.id.toolbar2);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        TextView textoRecibido = findViewById(R.id.textMensaje);
        Button btnRecibir = findViewById(R.id.btnRecibir);
        Button btnCancelar = findViewById(R.id.btnCancelar);

        String mensaje = getIntent().getStringExtra("mensaje");
        if (mensaje != null) {
            textoRecibido.setText(mensaje);
        }

        btnRecibir.setOnClickListener(v -> {
            Intent intent = new Intent();
            intent.putExtra("estado", "Recibido");
            setResult(Activity.RESULT_OK, intent);
            finish();
        });

        btnCancelar.setOnClickListener(v -> {
            Intent intent = new Intent();
            intent.putExtra("estado", "Cancelado");
            setResult(Activity.RESULT_OK, intent);
            finish();
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}