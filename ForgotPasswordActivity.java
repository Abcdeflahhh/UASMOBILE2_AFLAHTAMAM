package com.example.padukamamskieee;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class ForgotPasswordActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        TextInputEditText emailEditText = findViewById(R.id.emailEditText);
        MaterialButton resetButton = findViewById(R.id.resetButton);
        TextView backToLogin = findViewById(R.id.backToLogin);

        resetButton.setOnClickListener(v -> {
            String email = emailEditText.getText().toString().trim();
            if (email.isEmpty()) {
                Toast.makeText(this, "Silakan masukkan email Anda", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Instruksi reset password telah dikirim ke " + email, Toast.LENGTH_LONG).show();
                finish();
            }
        });

        backToLogin.setOnClickListener(v -> finish());
    }
}