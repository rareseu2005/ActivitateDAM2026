package com.example.laborator4;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.ListView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import android.widget.EditText;
import androidx.appcompat.app.AlertDialog;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private Button btnAdaugare;
    private Button btnAdaugareAI;
    private ListView lvFrigidere;

    private List<Frigider> listaFrigidere = new ArrayList<>();
    private ArrayAdapter<Frigider> adapter;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();
    private EditText etCautare;
    private Button btnCauta;
    private TextView tvNumarFrigidere;

    private ActivityResultLauncher<Intent> launcher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {

                        if (result.getResultCode() == RESULT_OK) {
                            afiseazaFrigidere();
                        }
                    }
            );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAdaugare = findViewById(R.id.btnAdaugare);
        btnAdaugareAI = findViewById(R.id.btnAdaugareAI);
        lvFrigidere = findViewById(R.id.lvFrigidere);
        etCautare = findViewById(R.id.etCautare);
        btnCauta = findViewById(R.id.btnCauta);
        tvNumarFrigidere = findViewById(R.id.tvNumarFrigidere);

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                listaFrigidere
        );

        lvFrigidere.setAdapter(adapter);

        btnAdaugare.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    AdaugareActivity.class
            );

            launcher.launch(intent);
        });

        btnAdaugareAI.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    AdaugareAIActivity.class
            );

            launcher.launch(intent);
        });
        btnCauta.setOnClickListener(v -> {

            String marca = etCautare.getText().toString().trim();

            if (marca.isEmpty()) {
                etCautare.setError("Introduceti marca!");
                return;
            }

            cautaFrigider(marca);
        });
        lvFrigidere.setOnItemLongClickListener((parent, view, position, id) -> {

            Frigider frigider = listaFrigidere.get(position);

            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Stergere frigider")
                    .setMessage("Doriti sa stergeti acest frigider?")
                    .setPositiveButton("Da", (dialog, which) -> {
                        stergeFrigider(frigider);
                    })
                    .setNegativeButton("Nu", null)
                    .show();

            return true;
        });
        lvFrigidere.setOnItemClickListener((parent, view, position, id) -> {

            Frigider frigider = listaFrigidere.get(position);

            EditText editCapacitate = new EditText(MainActivity.this);

            editCapacitate.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);

            editCapacitate.setText(String.valueOf(frigider.getCapacitate()));

            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Modificare frigider")
                    .setMessage("Introduceti noua capacitate:")
                    .setView(editCapacitate)
                    .setPositiveButton("Salveaza", (dialog, which) -> {

                        try {
                            int capacitateNoua = Integer.parseInt(
                                    editCapacitate.getText().toString().trim()
                            );

                            if (capacitateNoua > 0) {
                                modificaFrigider(frigider, capacitateNoua);
                            } else {
                                Toast.makeText(this,
                                        "Capacitate invalida!",
                                        Toast.LENGTH_SHORT).show();
                            }

                        } catch (NumberFormatException e) {
                            Toast.makeText(this,
                                    "Introduceti un numar valid!",
                                    Toast.LENGTH_SHORT).show();
                        }
                    })
                    .setNegativeButton("Anuleaza", null)
                    .show();
        });

        afiseazaFrigidere();
    }
    private void modificaFrigider(Frigider frigider, int capacitateNoua) {

        executor.execute(() -> {

            int capacitateVeche = frigider.getCapacitate();

            try {

                frigider.setCapacitate(capacitateNoua);

                AppDatabase db =
                        AppDatabase.getInstance(MainActivity.this);

                db.frigiderDAO().update(frigider);

                runOnUiThread(() -> {

                    Toast.makeText(
                            MainActivity.this,
                            "Frigider modificat cu succes!",
                            Toast.LENGTH_SHORT
                    ).show();

                    afiseazaFrigidere();
                });

            } catch (Exception e) {

                frigider.setCapacitate(capacitateVeche);

                runOnUiThread(() ->
                        Toast.makeText(
                                MainActivity.this,
                                "Eroare la modificare!",
                                Toast.LENGTH_SHORT
                        ).show()
                );
            }
        });
    }
    private void stergeFrigider(Frigider frigider) {

        executor.execute(() -> {

            try {

                AppDatabase db =
                        AppDatabase.getInstance(MainActivity.this);

                db.frigiderDAO().delete(frigider);

                runOnUiThread(() -> {

                    Toast.makeText(
                            MainActivity.this,
                            "Frigider sters cu succes!",
                            Toast.LENGTH_SHORT
                    ).show();

                    afiseazaFrigidere();
                });

            } catch (Exception e) {

                runOnUiThread(() ->
                        Toast.makeText(
                                MainActivity.this,
                                "Eroare la stergere!",
                                Toast.LENGTH_SHORT
                        ).show()
                );
            }
        });
    }
    private void cautaFrigider(String marca) {

        executor.execute(() -> {

            AppDatabase db =
                    AppDatabase.getInstance(MainActivity.this);

            Frigider frigider =
                    db.frigiderDAO().getByMarca(marca);

            runOnUiThread(() -> {

                if (frigider != null) {

                    Toast.makeText(
                            MainActivity.this,
                            frigider.toString(),
                            Toast.LENGTH_LONG
                    ).show();

                } else {

                    Toast.makeText(
                            MainActivity.this,
                            "Frigiderul nu a fost gasit!",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            });
        });
    }

    private void afiseazaFrigidere() {

        executor.execute(() -> {

            try {

                AppDatabase db =
                        AppDatabase.getInstance(MainActivity.this);

                List<Frigider> rezultate =
                        db.frigiderDAO().getAll();

                int numarFrigidere = db.frigiderDAO().count();

                runOnUiThread(() -> {

                    listaFrigidere.clear();

                    listaFrigidere.addAll(rezultate);

                    adapter.notifyDataSetChanged();

                    tvNumarFrigidere.setText(
                            "Numar frigidere: " + numarFrigidere
                    );
                });

            } catch (Exception e) {

                runOnUiThread(() -> {

                    Toast.makeText(
                            MainActivity.this,
                            "Eroare: " + e.getMessage(),
                            Toast.LENGTH_LONG
                    ).show();
                });
            }
        });
    }

    @Override
    protected void onDestroy() {
        executor.shutdown();
        super.onDestroy();
    }
}