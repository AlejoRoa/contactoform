package com.example.contactoform;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class DetalleContactoActivity extends AppCompatActivity {

    TextView tvNombre, tvFecha, tvTelefono, tvEmail, tvDescripcion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_contacto);

        tvNombre = findViewById(R.id.tvNombre);
        tvFecha = findViewById(R.id.tvFecha);
        tvTelefono = findViewById(R.id.tvTelefono);
        tvEmail = findViewById(R.id.tvEmail);
        tvDescripcion = findViewById(R.id.tvDescripcion);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            tvNombre.setText("Nombre: " + extras.getString("nombre"));
            tvFecha.setText("Fecha: " + extras.getString("fecha"));
            tvTelefono.setText("Teléfono: " + extras.getString("telefono"));
            tvEmail.setText("Email: " + extras.getString("email"));
            tvDescripcion.setText("Descripción: " + extras.getString("descripcion"));
        }
    }
}

