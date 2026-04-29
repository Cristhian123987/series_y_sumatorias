package com.example.seriesysumatorias;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etN;
    private Button btnGenerate;
    private TextView tvSeriesList, tvTotalSum;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etN = findViewById(R.id.etN);
        btnGenerate = findViewById(R.id.btnGenerate);
        tvSeriesList = findViewById(R.id.tvSeriesList);
        tvTotalSum = findViewById(R.id.tvTotalSum);

        btnGenerate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                generarSerie();
            }
        });
    }

    private void generarSerie() {
        String nStr = etN.getText().toString().trim();

        if (nStr.isEmpty()) {
            etN.setError("El campo no puede estar vacío");
            limpiarResultados();
            return;
        }

        int n;
        try {
            n = Integer.parseInt(nStr);
        } catch (NumberFormatException e) {
            etN.setError("Ingrese un valor numérico válido");
            limpiarResultados();
            return;
        }

        if (n <= 0) {
            etN.setError("El valor de n debe ser mayor a 0");
            limpiarResultados();
            return;
        }

        double valorAbsolutoActual = 1.0;
        double sumaTotal = 0.0;
        StringBuilder serieTexto = new StringBuilder("Serie: ");

        for (int i = 1; i <= n; i++) {

            double terminoActual;
            if (i % 2 == 0) {
                terminoActual = -valorAbsolutoActual;
            } else {
                terminoActual = valorAbsolutoActual;
            }

            String textoTermino;
            if (terminoActual % 1 == 0) {
                textoTermino = String.valueOf((int) terminoActual);
            } else {
                textoTermino = String.valueOf(terminoActual);
            }

            serieTexto.append(textoTermino);

            if (i < n) {
                serieTexto.append(", ");
            }

            sumaTotal += terminoActual;

            valorAbsolutoActual += (i + 0.5);
        }

        tvSeriesList.setText(serieTexto.toString());

        String textoSuma;
        if (sumaTotal % 1 == 0) {
            textoSuma = String.valueOf((int) sumaTotal);
        } else {
            textoSuma = String.valueOf(sumaTotal);
        }

        tvTotalSum.setText("Suma Total: " + textoSuma);
    }

    private void limpiarResultados() {
        tvSeriesList.setText("Serie: ");
        tvTotalSum.setText("Suma Total: 0");
    }
}