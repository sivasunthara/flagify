package com.example.flagify;

import com.bumptech.glide.Glide;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

public class GameActivity extends AppCompatActivity {

    ImageView flagImage;
    EditText guessInput;
    Button btnSubmit;
    TextView tvScore, tvTimer;

    ArrayList<Country> countriesList;
    int currentFlagIndex = 0;
    int score = 0;
    CountDownTimer countDownTimer;
    long timeLeftInMillis = 120000; // 2 minutes

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        flagImage = findViewById(R.id.flagImage);
        guessInput = findViewById(R.id.guessInput);
        btnSubmit = findViewById(R.id.btnSubmit);
        tvScore = findViewById(R.id.tvScore);
        tvTimer = findViewById(R.id.tvTimer);

        // Initialize countriesList from global DataStore
        countriesList = DataStore.countryList;

        if (countriesList == null || countriesList.isEmpty()) {
            Toast.makeText(this, "Failed to load countries. Please try again.", Toast.LENGTH_LONG).show();
            finish(); // close activity if no data
            return;
        }

        // Shuffle to randomize order
        Collections.shuffle(countriesList);

        btnSubmit.setOnClickListener(v -> {
            String userGuess = guessInput.getText().toString().trim();

            if (TextUtils.isEmpty(userGuess)) {
                Toast.makeText(this, "Please enter a guess", Toast.LENGTH_SHORT).show();
                return;
            }

            checkAnswer(userGuess);
        });

        startGame();
    }

    private void startGame() {
        score = 0;
        currentFlagIndex = 0;
        tvScore.setText("Score: 0");
        guessInput.setText("");
        startTimer();
        showNextFlag();
    }

    private void startTimer() {
        countDownTimer = new CountDownTimer(timeLeftInMillis, 1000) {
            public void onTick(long millisUntilFinished) {
                int seconds = (int) (millisUntilFinished / 1000);
                int minutes = seconds / 60;
                seconds = seconds % 60;
                tvTimer.setText(String.format(Locale.getDefault(), "Time Left: %02d:%02d", minutes, seconds));
            }

            public void onFinish() {
                endGame();
            }
        }.start();
    }

    private void showNextFlag() {
        if (currentFlagIndex >= 10 || currentFlagIndex >= countriesList.size()) {
            endGame();
            return;
        }

        Country currentCountry = countriesList.get(currentFlagIndex);

        Glide.with(this)
                .load(currentCountry.flagUrl)
                .into(flagImage);

        guessInput.setText("");
    }

    private void checkAnswer(String userGuess) {
        Country currentCountry = countriesList.get(currentFlagIndex);

        if (userGuess.equalsIgnoreCase(currentCountry.name)) {
            score++;
            Toast.makeText(this, "Correct! +1 point", Toast.LENGTH_SHORT).show();
        } else {
            // No negative score, just no point change
            Toast.makeText(this, "Wrong! No point lost", Toast.LENGTH_SHORT).show();
        }

        tvScore.setText("Score: " + score);
        currentFlagIndex++;
        showNextFlag();
    }

    private void endGame() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        Toast.makeText(this, "Game Over! Your score: " + score, Toast.LENGTH_LONG).show();

        Player.scores.add(score);

        finish(); // close GameActivity
    }
}
