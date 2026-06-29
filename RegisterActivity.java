package com.example.padukamamskieee;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        MaterialButton registerButton = findViewById(R.id.registerButton);
        TextView backToLogin = findViewById(R.id.backToLogin);

        registerButton.setOnClickListener(v -> {
            Toast.makeText(this, "Pendaftaran Berhasil!", Toast.LENGTH_SHORT).show();
            finish(); // Kembali ke Login
        });

        backToLogin.setOnClickListener(v -> finish());
    }
}