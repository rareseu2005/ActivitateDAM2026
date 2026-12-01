package com.example.laborator2_3;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.widget.Button;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import android.widget.Toast;

public class SecondActivity extends AppCompatActivity {
    private Button btnDeschide;
    private ActivityResultLauncher<Intent> launcher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {

                        if (result.getResultCode() == RESULT_OK
                                && result.getData() != null) {

                            Intent intent = result.getData();

                            String mesaj = intent.getStringExtra("mesaj");
                            int suma = intent.getIntExtra("suma", 0);

                            Toast.makeText(
                                    SecondActivity.this,
                                    mesaj + " Suma: " + suma,
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                    }
            );
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_second);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnDeschide = findViewById(R.id.btnDeschide);

        btnDeschide.setOnClickListener(v -> {

            Intent intent = new Intent(
                    SecondActivity.this,
                    ThirdActivity.class
            );

            Bundle bundle = new Bundle();

            bundle.putString("mesaj", "Salut!");
            bundle.putInt("numar1", 10);
            bundle.putInt("numar2", 20);

            intent.putExtras(bundle);

            launcher.launch(intent);
        });    }
}