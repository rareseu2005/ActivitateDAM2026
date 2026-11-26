package com.example.laborator9;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnVreme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnVreme = findViewById(R.id.btnVreme);

        btnVreme.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    WeatherActivity.class
            );

            startActivity(intent);
        });
    }
}