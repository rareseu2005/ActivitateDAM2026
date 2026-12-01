package com.example.laborator2_3;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Toast;
import android.content.Intent;
import android.widget.Button;

public class ThirdActivity extends AppCompatActivity {
    private Button btnTrimite;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_third);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnTrimite = findViewById(R.id.btnTrimite);

        Bundle bundle = getIntent().getExtras();

        if (bundle != null) {

            String mesaj = bundle.getString("mesaj");
            int numar1 = bundle.getInt("numar1");
            int numar2 = bundle.getInt("numar2");

            Toast.makeText(this,
                    mesaj + " " + numar1 + " " + numar2,
                    Toast.LENGTH_LONG).show();

            btnTrimite.setOnClickListener(v -> {

                int suma = numar1 + numar2;

                Intent intent = new Intent();

                Bundle rezultat = new Bundle();

                rezultat.putString("mesaj", "Suma a fost calculata!");
                rezultat.putInt("suma", suma);

                intent.putExtras(rezultat);

                setResult(RESULT_OK, intent);

                finish();
            });
        }
    }
}