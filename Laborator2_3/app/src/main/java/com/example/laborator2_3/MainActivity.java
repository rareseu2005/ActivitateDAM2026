package com.example.laborator2_3;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import android.util.Log;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    @Override
    protected  void onStart(){
        super.onStart();
        Log.e("CicluViata", "onStart");
        Log.w("CicluViata", "onStart");
        Log.d("CicluViata", "onStart");
        Log.i("CicluViata", "onStart");
        Log.v("CicluViata", "onStart");
    }
    @Override
    protected  void onResume(){
        super.onResume();
        Log.e("CicluViata", "onResume");
        Log.w("CicluViata", "onResume");
        Log.d("CicluViata", "onResume");
        Log.i("CicluViata", "onResume");
        Log.v("CicluViata", "onResume");
    }
    @Override
    protected  void onPause(){
        super.onPause();
        Log.e("CicluViata", "onPause");
        Log.w("CicluViata", "onPause");
        Log.d("CicluViata", "onPause");
        Log.i("CicluViata", "onPause");
        Log.v("CicluViata", "onPause");
    }
    @Override
    protected  void onStop(){
        super.onStop();
        Log.e("CicluViata", "onStop");
        Log.w("CicluViata", "onStop");
        Log.d("CicluViata", "onStop");
        Log.i("CicluViata", "onStop");
        Log.v("CicluViata", "onStop");
    }

}
