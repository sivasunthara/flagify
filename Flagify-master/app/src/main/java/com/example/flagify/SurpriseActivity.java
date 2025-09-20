package com.example.flagify;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class SurpriseActivity extends AppCompatActivity {

    TextView tvFact;
    Button btnShowFact;

    // Simple list of country fun facts (can expand!)
    String[] facts = {
            "Canada has the longest coastline in the world.",
            "Brazil is home to the Amazon Rainforest.",
            "Australia is wider than the moon.",
            "Japan consists of over 6,800 islands.",
            "Russia spans 11 time zones.",
            "Egypt is home to one of the oldest civilizations.",
            "India is the world's largest democracy.",
            "Norway has a town called Hell.",
            "Kenya is known as the birthplace of mankind.",
            "New Zealand was the first country to give women the right to vote."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_surprise);

        tvFact = findViewById(R.id.tvFact);
        btnShowFact = findViewById(R.id.btnShowFact);

        btnShowFact.setOnClickListener(v -> {
            int randomIndex = new Random().nextInt(facts.length);
            tvFact.setText(facts[randomIndex]);
        });
    }
}
