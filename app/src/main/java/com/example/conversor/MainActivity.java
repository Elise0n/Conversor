package com.example.conversor;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.conversor.ConverterViewModel;
import com.example.conversor.R;

public class MainActivity extends AppCompatActivity {

    private ConverterViewModel vm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RadioGroup rgOpciones = findViewById(R.id.rgOpciones);
        RadioButton rbPesosADolares = findViewById(R.id.rbPesosADolares);
        RadioButton rbDolaresAPesos = findViewById(R.id.rbDolaresAPesos);
        EditText etPesos = findViewById(R.id.etPesos);
        EditText etDolares = findViewById(R.id.etDolares);
        Button btConvertir = findViewById(R.id.btConvertir);
        TextView tvResultado = findViewById(R.id.tvResultado);

        vm = new ViewModelProvider(this).get(ConverterViewModel.class);

        // Observa habilitación de campos
        vm.getHabilitarPesos().observe(this, enable -> {
            etPesos.setEnabled(enable);
            if (!enable) etPesos.setText(""); // limpiar al deshabilitar
        });

        vm.getHabilitarDolares().observe(this, enable -> {
            etDolares.setEnabled(enable);
            if (!enable) etDolares.setText(""); // limpiar al deshabilitar
        });

        // Resultado y errores
        vm.getResultado().observe(this, txt -> tvResultado.setText(txt));
        vm.getError().observe(this, msg -> {
            if (msg != null) Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
        });

        // Radios → cambian el modo
        rgOpciones.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == rbPesosADolares.getId()) {
                vm.setModoPesosADolares();
            }if (checkedId == rbDolaresAPesos.getId()) {
                vm.setModoDolaresAPesos();
            }
        });

        // Botón convertir
        btConvertir.setOnClickListener(v -> {
            vm.convertir(
                    etPesos.getText().toString(),
                    etDolares.getText().toString()
            );
        });

        // Estado inicial
        vm.setModoPesosADolares();
    }
}
