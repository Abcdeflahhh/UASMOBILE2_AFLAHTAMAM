package com.example.padukamamskieee;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;

public class GoogleLoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_google_login);

        MaterialCardView accountCard = findViewById(R.id.accountCard);
        TextView backToLogin = findViewById(R.id.backToLogin);

        accountCard.setOnClickListener(v -> {
            Toast.makeText(this, "Login Google Berhasil!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(GoogleLoginActivity.this, HomeActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        backToLogin.setOnClickListener(v -> finish());
    }
}