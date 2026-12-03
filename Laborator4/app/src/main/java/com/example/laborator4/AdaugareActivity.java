package com.example.laborator4;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.EditText;
import android.widget.CheckBox;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.RatingBar;
import android.widget.Switch;
import android.widget.Button;
import android.widget.ArrayAdapter;
import android.content.Intent;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import android.widget.Toast;

public class AdaugareActivity extends AppCompatActivity {

    private EditText etMarca;

    private EditText etCapacitate;
    private CheckBox cbCongelator;
    private RadioGroup rgTip;
    private Spinner spClasaEnergetica;
    private RatingBar rbRating;
    private Switch swPornit;
    private Button btnSalveaza;


    protected int getLayoutId() {
        return R.layout.activity_adaugare;
    }
    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(getLayoutId());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        etMarca = findViewById(R.id.etMarca);
        etCapacitate = findViewById(R.id.etCapacitate);
        cbCongelator = findViewById(R.id.cbCongelator);
        rgTip = findViewById(R.id.rgTip);
        spClasaEnergetica = findViewById(R.id.spClasaEnergetica);
        rbRating = findViewById(R.id.rbRating);
        swPornit = findViewById(R.id.swPornit);
        btnSalveaza = findViewById(R.id.btnSalveaza);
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
                etCapacitate.setError("Introduceti capacitatea corect!");
                return;
            }

            boolean areCongelator = cbCongelator.isChecked();

            RadioButton radioSelectat =
                    findViewById(rgTip.getCheckedRadioButtonId());

            String tip = radioSelectat.getText().toString();

            String clasaEnergetica =
                    spClasaEnergetica.getSelectedItem().toString();

            float rating = rbRating.getRating();

            boolean estePornit = swPornit.isChecked();

            Frigider frigider = new Frigider(
                    marca,
                    capacitate,
                    areCongelator,
                    tip,
                    clasaEnergetica,
                    rating,
                    estePornit
            );

            btnSalveaza.setEnabled(false);

            executor.execute(() -> {

                try {

                    AppDatabase db =
                            AppDatabase.getInstance(AdaugareActivity.this);

                    db.frigiderDAO().insert(frigider);

                    runOnUiThread(() -> {

                        Toast.makeText(
                                AdaugareActivity.this,
                                "Frigider salvat in baza de date!",
                                Toast.LENGTH_SHORT
                        ).show();

                        Intent intent = new Intent();

                        Bundle bundle = new Bundle();

                        bundle.putString("marca", marca);
                        bundle.putInt("capacitate", capacitate);
                        bundle.putBoolean("areCongelator", areCongelator);
                        bundle.putString("tip", tip);
                        bundle.putString("clasaEnergetica", clasaEnergetica);
                        bundle.putFloat("rating", rating);
                        bundle.putBoolean("estePornit", estePornit);

                        intent.putExtras(bundle);

                        setResult(RESULT_OK, intent);

                        finish();
                    });

                } catch (Exception e) {

                    runOnUiThread(() -> {
                        btnSalveaza.setEnabled(true);

                        Toast.makeText(
                                AdaugareActivity.this,
                                "Eroare: " + e.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    });
                }
            });
        });
    }
    @Override
    protected void onDestroy() {
        executor.shutdown();
        super.onDestroy();
    }
}
