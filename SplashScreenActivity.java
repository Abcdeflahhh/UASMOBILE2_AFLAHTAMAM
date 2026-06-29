package com.example.padukamamskieee;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SplashScreenActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1. Mengaktifkan fitur Edge-to-Edge untuk tampilan layar penuh modern
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash_screen);

        // 2. Menangani padding sistem (agar konten tidak tertutup status bar/navigasi)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 3. Menjalankan Animasi Interaktif (Logo, Nama App, dan Slogan)
        setupAnimations();

        // 4. Penjadwalan perpindahan ke LocationActivity (Dinamis)
        startNavigationTimer();
    }

    private void setupAnimations() {
        // Memuat animasi bawaan Android (Fade In)
        Animation fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in);
        fadeIn.setDuration(1500); // Durasi 1.5 detik agar terlihat smooth

        // Pastikan ID ini ada di activity_splash_screen.xml Anda yang terbaru
        if (findViewById(R.id.logoCard) != null) {
            findViewById(R.id.logoCard).startAnimation(fadeIn);
        }
        findViewById(R.id.appNameTextView).startAnimation(fadeIn);
        findViewById(R.id.sloganTextView).startAnimation(fadeIn);
    }

    private void startNavigationTimer() {
        // Menggunakan Looper.getMainLooper() adalah cara yang direkomendasikan
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            // Berpindah ke LocationActivity sesuai alur aplikasi Anda
            Intent intent = new Intent(SplashScreenActivity.this, LocationActivity.class);
            startActivity(intent);

            // Transisi halus antar Activity
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);

            // Tutup Splash Screen agar tidak bisa kembali dengan tombol back
            finish();
        }, 4000); // Durasi 4 detik (pas untuk menikmati animasi)
    }
}