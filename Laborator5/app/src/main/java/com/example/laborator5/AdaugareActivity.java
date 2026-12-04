package com.example.laborator5;

import android.os.Bundle;
import android.content.Intent;
import android.widget.EditText;
import android.widget.CheckBox;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.RatingBar;
import android.widget.Switch;
import android.widget.Button;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AppCompatActivity;

public class AdaugareActivity extends AppCompatActivity {

    private EditText etMarca;
    private EditText etCapacitate;
    private CheckBox cbCongelator;
    private RadioGroup rgTip;
    private Spinner spClasaEnergetica;
    private RatingBar rbRating;
    private Switch swPornit;
    private Button btnSalveaza;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adaugare);

        // Initializarea componentelor grafice

        etMarca = findViewById(R.id.etMarca);
        etCapacitate = findViewById(R.id.etCapacitate);
        cbCongelator = findViewById(R.id.cbCongelator);
        rgTip = findViewById(R.id.rgTip);
        spClasaEnergetica = findViewById(R.id.spClasaEnergetica);
        rbRating = findViewById(R.id.rbRating);
        swPornit = findViewById(R.id.swPornit);
        btnSalveaza = findViewById(R.id.btnSalveaza);

        // Popularea Spinner-ului

        String[] clase = {"A", "B", "C", "D", "E", "F", "G"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                clase
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spClasaEnergetica.setAdapter(adapter);

        // Evenimentul butonului de salvare

        btnSalveaza.setOnClickListener(v -> {

            String marca = etMarca.getText().toString().trim();

            if (marca.isEmpty()) {
                etMarca.setError("Introduceti marca!");
                return;
            }

            int capacitate;

            try {
                capacitate = Integer.parseInt(
                        etCapacitate.getText().toString().trim()
                );

                if (capacitate <= 0) {
                    etCapacitate.setError("Introduceti o valoare pozitiva!");
                    return;
                }

            } catch (NumberFormatException e) {
                etCapacitate.setError("Capacitate invalida!");
                return;
            }

            boolean areCongelator = cbCongelator.isChecked();

            RadioButton radioSelectat =
                    findViewById(rgTip.getCheckedRadioButtonId());

            if (radioSelectat == null) {
                return;
            }

            String tip = radioSelectat.getText().toString();

            String clasaEnergetica =
                    spClasaEnergetica.getSelectedItem().toString();

            float rating = rbRating.getRating();

            boolean estePornit = swPornit.isChecked();

            // Crearea obiectului

            Frigider frigider = new Frigider(
                    marca,
                    capacitate,
                    areCongelator,
                    tip,
                    clasaEnergetica,
                    rating,
                    estePornit
            );

            // Transmiterea obiectului prin Bundle

            Intent intent = new Intent();

            Bundle bundle = new Bundle();

            bundle.putSerializable("frigider", frigider);

            intent.putExtras(bundle);

            setResult(RESULT_OK, intent);

            finish();
        });
    }
}