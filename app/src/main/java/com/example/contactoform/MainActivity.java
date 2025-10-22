package com.example.contactoform;

import androidx.appcompat.app.AppCompatActivity;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    EditText etNombre, etTelefono, etEmail, etDescripcion;
    TextView tvFechaSeleccionada;
    Button btnFecha, btnEnviar;
    String fechaSeleccionada = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNombre = findViewById(R.id.etNombre);
        etTelefono = findViewById(R.id.etTelefono);
        etEmail = findViewById(R.id.etEmail);
        etDescripcion = findViewById(R.id.etDescripcion);
        tvFechaSeleccionada = findViewById(R.id.tvFechaSeleccionada);
        btnFecha = findViewById(R.id.btnFecha);
        btnEnviar = findViewById(R.id.btnEnviar);

        btnFecha.setOnClickListener(v -> {
            final Calendar c = Calendar.getInstance();
            int year = c.get(Calendar.YEAR);
            int month = c.get(Calendar.MONTH);
            int day = c.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePicker = new DatePickerDialog(this,
                    (view, year1, monthOfYear, dayOfMonth) -> {
                        fechaSeleccionada = dayOfMonth + "/" + (monthOfYear + 1) + "/" + year1;
                        tvFechaSeleccionada.setText(fechaSeleccionada);
                    }, year, month, day);
            datePicker.show();
        });

        btnEnviar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DetalleContactoActivity.class);
            intent.putExtra("nombre", etNombre.getText().toString());
            intent.putExtra("telefono", etTelefono.getText().toString());
            intent.putExtra("email", etEmail.getText().toString());
            intent.putExtra("descripcion", etDescripcion.getText().toString());
            intent.putExtra("fecha", fechaSeleccionada);
            startActivity(intent);
        });
    }
}
