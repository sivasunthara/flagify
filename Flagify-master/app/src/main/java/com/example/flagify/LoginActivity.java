package com.example.flagify;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText editUsername;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // 🔗 Link UI
        editUsername = findViewById(R.id.editUsername);
        btnLogin = findViewById(R.id.btnLogin);

        // ▶️ On Button Click
        btnLogin.setOnClickListener(v -> {
            String name = editUsername.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
            } else {
                // 💾 Save to SharedPreferences (optional)
                SharedPreferences sp = getSharedPreferences("FlagifyUser", MODE_PRIVATE);
                sp.edit().putString("username", name).apply();

                // 👤 Save to global Player class
                Player.name = name;
                Player.scores.clear(); // reset scores each login

                // 👉 Go to MainActivity
                startActivity(new Intent(LoginActivity.this, MainActivity.class));
                finish();
            }
        });
    }
}
