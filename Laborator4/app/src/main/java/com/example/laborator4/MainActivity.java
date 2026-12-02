package com.example.laborator4;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

public class MainActivity extends AppCompatActivity {

    private Button btnAdaugare;
    private TextView tvRezultat;
    private Button btnAdaugareAI;

    private ActivityResultLauncher<Intent> launcher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {

                        if (result.getResultCode() == RESULT_OK
                                && result.getData() != null) {

                            Bundle bundle =
                                    result.getData().getExtras();

                            if (bundle != null) {

                                Frigider frigider = new Frigider(
                                        bundle.getString("marca"),
                                        bundle.getInt("capacitate"),
                                        bundle.getBoolean("areCongelator"),
                                        bundle.getString("tip"),
                                        bundle.getString("clasaEnergetica"),
                                        bundle.getFloat("rating"),
                                        bundle.getBoolean("estePornit")
                                );

                                tvRezultat.setText(
                                        frigider.toString()
                                );
                            }
                        }
                    }
            );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAdaugare = findViewById(R.id.btnAdaugare);
        tvRezultat = findViewById(R.id.tvRezultat);
        btnAdaugareAI = findViewById(R.id.btnAdaugareAI);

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
    }
}