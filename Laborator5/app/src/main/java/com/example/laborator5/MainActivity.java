package com.example.laborator5;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private Button btnAdaugare;
    private Button btnAfisare;
    private TextView tvNumar;

    private ArrayList<Frigider> listaFrigidere = new ArrayList<>();

    private ActivityResultLauncher<Intent> launcher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {

                        if (result.getResultCode() == RESULT_OK
                                && result.getData() != null) {

                            Bundle bundle = result.getData().getExtras();

                            if (bundle != null) {

                                Frigider frigider =
                                        (Frigider) bundle.getSerializable("frigider");

                                if (frigider != null) {

                                    listaFrigidere.add(frigider);

                                    tvNumar.setText(
                                            "Numar frigidere: "
                                                    + listaFrigidere.size()
                                    );

                                    Toast.makeText(
                                            this,
                                            "Frigider adaugat cu succes!",
                                            Toast.LENGTH_SHORT
                                    ).show();
                                }
                            }
                        }
                    }
            );
    private ActivityResultLauncher<Intent> launcherAfisare =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {

                        if (result.getResultCode() == RESULT_OK
                                && result.getData() != null) {

                            Bundle bundle = result.getData().getExtras();

                            if (bundle != null) {

                                ArrayList<Frigider> listaPrimita =
                                        (ArrayList<Frigider>)
                                                bundle.getSerializable("listaFrigidere");

                                if (listaPrimita != null) {

                                    listaFrigidere = listaPrimita;

                                    tvNumar.setText(
                                            "Numar frigidere: "
                                                    + listaFrigidere.size()
                                    );
                                }
                            }
                        }
                    }
            );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAdaugare = findViewById(R.id.btnAdaugare);
        btnAfisare = findViewById(R.id.btnAfisare);
        tvNumar = findViewById(R.id.tvNumar);

        btnAdaugare.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    AdaugareActivity.class
            );

            launcher.launch(intent);
        });
        btnAfisare.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    AfisareActivity.class
            );

            Bundle bundle = new Bundle();

            bundle.putSerializable("listaFrigidere", listaFrigidere);

            intent.putExtras(bundle);

            launcherAfisare.launch(intent);
        });

    }
}