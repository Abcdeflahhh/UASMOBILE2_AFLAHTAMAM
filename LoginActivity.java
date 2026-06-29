package com.example.padukamamskieee;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText usernameEditText;
    private TextInputEditText passwordEditText;
    private TextInputLayout usernameInputLayout;
    private TextInputLayout passwordInputLayout;
    private Button loginButton;
    private MaterialButton googleLoginButton;
    private TextView forgotPasswordTextView;
    private TextView registerTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // --- 1. Inisialisasi Views ---
        usernameInputLayout = findViewById(R.id.usernameInputLayout);
        usernameEditText = findViewById(R.id.UsernameEditText);
        passwordInputLayout = findViewById(R.id.passwordInputLayout);
        passwordEditText = findViewById(R.id.PasswordEditText);
        loginButton = findViewById(R.id.lgnbutton);
        googleLoginButton = findViewById(R.id.googleLogin);
        forgotPasswordTextView = findViewById(R.id.forgotpass);
        registerTextView = findViewById(R.id.havepass);

        // --- 2. Tambahkan Sentuhan Dinamis (Animasi Fade-In saat App dibuka) ---
        Animation fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in);
        fadeIn.setDuration(1000);

        if (findViewById(R.id.appLogo) != null) {
            findViewById(R.id.appLogo).startAnimation(fadeIn);
        }
        usernameInputLayout.startAnimation(fadeIn);
        passwordInputLayout.startAnimation(fadeIn);
        loginButton.startAnimation(fadeIn);
        forgotPasswordTextView.startAnimation(fadeIn);
        registerTextView.startAnimation(fadeIn);

        // --- 3. Menetapkan Event Listeners ---

        // Tombol Login Utama
        loginButton.setOnClickListener(v -> attemptLogin());

        // Tombol Google Login (Sekarang pindah ke GoogleLoginActivity)
        googleLoginButton.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, GoogleLoginActivity.class);
            startActivity(intent);
        });

        // Tombol Lupa Password (Pindah ke ForgotPasswordActivity)
        forgotPasswordTextView.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, ForgotPasswordActivity.class);
            startActivity(intent);
        });

        // Tombol Daftar (Pindah ke RegisterActivity)
        registerTextView.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }

    /**
     * Metode untuk memproses validasi input dan navigasi ke HomeActivity
     */
    private void attemptLogin() {
        String username = usernameEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        // Reset error state agar bersih setiap kali tombol ditekan
        usernameInputLayout.setError(null);
        passwordInputLayout.setError(null);

        boolean cancel = false;
        View focusView = null;

        // Validasi Input Password
        if (password.isEmpty()) {
            passwordInputLayout.setError("Password wajib diisi!");
            focusView = passwordEditText;
            cancel = true;
        }

        // Validasi Input Username
        if (username.isEmpty()) {
            usernameInputLayout.setError("Username atau Email wajib diisi!");
            focusView = usernameEditText;
            cancel = true;
        }

        if (cancel) {
            // Jika ada yang kosong, arahkan kursor ke input yang salah
            focusView.requestFocus();
        } else {
            // --- LOGIKA LOGIN (SIMULASI) ---
            if (username.equals("admin") && password.equals("admin123")) {

                Toast.makeText(this, "Login Berhasil! Selamat datang di PIESHOP.", Toast.LENGTH_SHORT).show();

                // Pindah ke HomeActivity
                Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
                intent.putExtra("USERNAME", username);
                startActivity(intent);

                // Tambahkan animasi transisi Fade agar terlihat profesional
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);

                // Tutup LoginActivity agar user tidak bisa kembali ke halaman login setelah masuk
                finish();

            } else {
                // Tampilkan error jika kredensial salah
                Toast.makeText(this, "Login Gagal. Gunakan username 'admin' dan password 'admin123'", Toast.LENGTH_LONG).show();
                passwordInputLayout.setError("Username atau Password salah!");
            }
        }
    }
}