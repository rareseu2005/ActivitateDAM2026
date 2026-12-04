package com.example.laborator5;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import android.widget.Toast;
import android.content.Intent;
import androidx.appcompat.app.AlertDialog;

public class AfisareActivity extends AppCompatActivity {

    private ListView lvFrigidere;
    private ArrayList<Frigider> listaFrigidere = new ArrayList<>();
    private ArrayAdapter<Frigider> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_afisare);

        lvFrigidere = findViewById(R.id.lvFrigidere);

        // Preluarea listei din Bundle

        Bundle bundle = getIntent().getExtras();

        if (bundle != null) {

            ArrayList<Frigider> listaPrimita =
                    (ArrayList<Frigider>)
                            bundle.getSerializable("listaFrigidere");

            if (listaPrimita != null) {
                listaFrigidere = listaPrimita;
            }
        }



        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                listaFrigidere
        );

        lvFrigidere.setAdapter(adapter);
        lvFrigidere.setOnItemClickListener((parent, view, position, id) -> {

            Frigider frigider = listaFrigidere.get(position);

            Toast.makeText(
                    AfisareActivity.this,
                    frigider.toString(),
                    Toast.LENGTH_LONG
            ).show();
        });
        lvFrigidere.setOnItemLongClickListener((parent, view, position, id) -> {

            new AlertDialog.Builder(AfisareActivity.this)
                    .setTitle("Stergere frigider")
                    .setMessage("Doriti sa stergeti acest frigider?")
                    .setPositiveButton("Da", (dialog, which) -> {

                        listaFrigidere.remove(position);

                        adapter.notifyDataSetChanged();

                        Intent intent = new Intent();

                        Bundle bundleRezultat = new Bundle();

                        bundleRezultat.putSerializable("listaFrigidere", listaFrigidere);

                        intent.putExtras(bundleRezultat);

                        setResult(RESULT_OK, intent);

                        Toast.makeText(
                                AfisareActivity.this,
                                "Frigider sters!",
                                Toast.LENGTH_SHORT
                        ).show();

                    })
                    .setNegativeButton("Nu", null)
                    .show();

            return true;
        });
    }
}