package com.example.laborator9;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Spinner;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class WeatherActivity extends AppCompatActivity {

    private EditText etOras;
    private Button btnCauta;
    private TextView tvRezultat;
    private Spinner spPerioada;

    private final String API_KEY = "cheie api";

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    private final Handler handler =
            new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wheater);

        etOras = findViewById(R.id.etOras);
        btnCauta = findViewById(R.id.btnCauta);
        tvRezultat = findViewById(R.id.tvRezultat);
        spPerioada = findViewById(R.id.spPerioada);



        String[] perioade = {"1 zi", "5 zile"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                perioade
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spPerioada.setAdapter(adapter);

        // Evenimentul de apasare a butonului

        btnCauta.setOnClickListener(v -> {

            String oras = etOras.getText().toString().trim();

            if (oras.isEmpty()) {
                etOras.setError("Introduceti un oras!");
                return;
            }

            String perioada =
                    spPerioada.getSelectedItemPosition() == 0
                            ? "1day" : "5day";

            cautaOras(oras, perioada);
        });
    }



    private void cautaOras(String oras, String perioada) {

        tvRezultat.setText("Se cauta...");

        executor.execute(() -> {

            HttpURLConnection conn = null;

            try {

                String link =
                        "https://dataservice.accuweather.com/locations/v1/cities/search?q="
                                + URLEncoder.encode(oras, "UTF-8");

                URL url = new URL(link);

                conn = (HttpURLConnection) url.openConnection();

                conn.setRequestMethod("GET");

                conn.setRequestProperty(
                        "Authorization", "Bearer " + API_KEY
                );

                conn.setConnectTimeout(10000);
                conn.setReadTimeout(10000);

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(conn.getInputStream())
                );

                StringBuilder builder = new StringBuilder();

                String linie;

                while ((linie = reader.readLine()) != null) {
                    builder.append(linie);
                }

                reader.close();

                JSONArray vector =
                        new JSONArray(builder.toString());

                if (vector.length() == 0) {

                    handler.post(() ->
                            tvRezultat.setText(
                                    "Orasul nu a fost gasit!"
                            )
                    );

                    return;
                }

                JSONObject obiect = vector.getJSONObject(0);

                String cheieOras = obiect.getString("Key");

                obtineVremea(cheieOras, perioada);

            } catch (Exception e) {

                handler.post(() ->
                        tvRezultat.setText(
                                "Eroare: " + e.getMessage()
                        )
                );

            } finally {

                if (conn != null) {
                    conn.disconnect();
                }
            }
        });
    }


    private void obtineVremea(String cheieOras, String perioada) {

        HttpURLConnection conn = null;

        try {

            String link =
                    "https://dataservice.accuweather.com/forecasts/v1/daily/"
                            + perioada + "/" + cheieOras + "?metric=true";

            URL url = new URL(link);

            conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("GET");

            conn.setRequestProperty(
                    "Authorization", "Bearer " + API_KEY
            );

            conn.setConnectTimeout(10000);
            conn.setReadTimeout(10000);

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream())
            );

            StringBuilder builder = new StringBuilder();

            String linie;

            while ((linie = reader.readLine()) != null) {
                builder.append(linie);
            }

            reader.close();

            JSONObject obiect =
                    new JSONObject(builder.toString());

            JSONArray prognoze =
                    obiect.getJSONArray("DailyForecasts");

            StringBuilder rezultat = new StringBuilder();

            rezultat.append("Codul orasului: ")
                    .append(cheieOras)
                    .append("\n\n");



            for (int i = 0; i < prognoze.length(); i++) {

                JSONObject zi = prognoze.getJSONObject(i);

                JSONObject temperatura =
                        zi.getJSONObject("Temperature");

                JSONObject minim =
                        temperatura.getJSONObject("Minimum");

                JSONObject maxim =
                        temperatura.getJSONObject("Maximum");

                double tempMin = minim.getDouble("Value");
                double tempMax = maxim.getDouble("Value");

                rezultat.append("Ziua ")
                        .append(i + 1)
                        .append("\n");

                rezultat.append("Temperatura minima: ")
                        .append(tempMin)
                        .append(" °C\n");

                rezultat.append("Temperatura maxima: ")
                        .append(tempMax)
                        .append(" °C\n\n");
            }


            handler.post(() ->
                    tvRezultat.setText(rezultat.toString())
            );

        } catch (Exception e) {

            handler.post(() ->
                    tvRezultat.setText(
                            "Eroare: " + e.getMessage()
                    )
            );

        } finally {

            if (conn != null) {
                conn.disconnect();
            }
        }
    }

    @Override
    protected void onDestroy() {
        executor.shutdownNow();
        super.onDestroy();
    }
}