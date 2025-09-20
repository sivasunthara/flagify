package com.example.flagify;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class CapitalFinderActivity extends AppCompatActivity {

    EditText etCountryName;
    Button btnFindCapital;
    TextView tvCapitalResult;

    RequestQueue requestQueue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_capital_finder);

        etCountryName = findViewById(R.id.etCountryName);
        btnFindCapital = findViewById(R.id.btnFindCapital);
        tvCapitalResult = findViewById(R.id.tvCapitalResult);

        requestQueue = Volley.newRequestQueue(this);

        btnFindCapital.setOnClickListener(v -> {
            String countryName = etCountryName.getText().toString().trim();
            if (countryName.isEmpty()) {
                Toast.makeText(this, "Please enter a country name", Toast.LENGTH_SHORT).show();
                return;
            }
            findCapital(countryName);
        });
    }

    private void findCapital(String countryName) {
        String url = "https://restcountries.com/v3.1/name/" + countryName;

        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(
                Request.Method.GET, url, null,
                response -> {
                    try {
                        if (response.length() == 0) {
                            tvCapitalResult.setText("No results found.");
                            return;
                        }
                        JSONObject country = response.getJSONObject(0);

                        // Capital is a JSON array, get first element
                        JSONArray capitalArray = country.getJSONArray("capital");
                        String capital = capitalArray.getString(0);

                        tvCapitalResult.setText("Capital: " + capital);

                    } catch (JSONException e) {
                        e.printStackTrace();
                        tvCapitalResult.setText("Error parsing data.");
                    }
                },
                error -> {
                    error.printStackTrace();
                    tvCapitalResult.setText("Country not found or network error.");
                }
        );

        requestQueue.add(jsonArrayRequest);
    }
}
