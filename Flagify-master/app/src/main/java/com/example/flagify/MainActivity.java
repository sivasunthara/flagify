package com.example.flagify;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    TextView welcomeText;
    Button btnStartGame, btnScoreboard, btnCapitalFinder, btnSurprise;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Link UI elements
        welcomeText = findViewById(R.id.welcomeText);
        btnStartGame = findViewById(R.id.btnStartGame);
        btnScoreboard = findViewById(R.id.btnScoreboard);
        btnCapitalFinder = findViewById(R.id.btnCapitalFinder);
        btnSurprise = findViewById(R.id.btnSurprise);

        // Show logged-in user's name
        welcomeText.setText("Welcome, " + Player.name + "!");

        // Load all countries on app start
        fetchAllCountries();

        // Navigation buttons
        btnStartGame.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, GameActivity.class)));

        btnScoreboard.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ScoreboardActivity.class)));

        btnCapitalFinder.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, CapitalFinderActivity.class)));

        btnSurprise.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, SurpriseActivity.class)));
    }

    private void fetchAllCountries() {
        String url = "https://restcountries.com/v3.1/all?fields=name,capital,flags";
        RequestQueue queue = Volley.newRequestQueue(this);

        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        DataStore.countryList.clear();
                        for (int i = 0; i < response.length(); i++) {
                            JSONObject obj = response.getJSONObject(i);

                            // Country name
                            JSONObject nameObj = obj.getJSONObject("name");
                            String countryName = nameObj.getString("common");

                            // Capital
                            String capital = "Unknown";
                            if (obj.has("capital")) {
                                JSONArray capArr = obj.getJSONArray("capital");
                                if (capArr.length() > 0) {
                                    capital = capArr.getString(0);
                                }
                            }

                            // Flag URL
                            JSONObject flags = obj.getJSONObject("flags");
                            String flagUrl = flags.getString("png");

                            // Add to list
                            DataStore.countryList.add(new Country(countryName, capital, flagUrl));
                        }

                        Toast.makeText(this, "Loaded " + DataStore.countryList.size() + " countries", Toast.LENGTH_SHORT).show();

                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Parsing error", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    error.printStackTrace();
                    Toast.makeText(this, "Network error: " + error.getMessage(), Toast.LENGTH_LONG).show();
                });

        queue.add(request);
    }
}
