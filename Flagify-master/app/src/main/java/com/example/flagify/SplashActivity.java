package com.example.flagify;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    ProgressBar progressBar;
    TextView percentText, loadingMsg;
    Handler handler = new Handler();
    int progress = 0;

    String[] messages = {
            "Loading countries...",
            "Preparing flags...",
            "Good luck guessing!"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        progressBar = findViewById(R.id.progressBar);
        percentText = findViewById(R.id.percentText);
        loadingMsg = findViewById(R.id.loadingMsg);

        simulateLoading();
    }

    private void simulateLoading() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (progress < 100) {
                    progress++;
                    progressBar.setProgress(progress);
                    percentText.setText(progress + "%");

                    if (progress == 90) loadingMsg.setText(messages[0]);
                    if (progress == 95) loadingMsg.setText(messages[1]);
                    if (progress == 99) loadingMsg.setText(messages[2]);

                    handler.postDelayed(this, 30); // speed of animation
                } else {
                    // Navigate to LoginActivity when loading completes
                    startActivity(new Intent(SplashActivity.this, LoginActivity.class));
                    finish();
                }
            }
        }, 30);
    }
}
