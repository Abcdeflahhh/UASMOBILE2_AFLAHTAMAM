package com.example.padukamamskieee;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.example.padukamamskieee.databinding.ActivityLocationBinding;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class LocationActivity extends AppCompatActivity {

    private static final int LOCATION_REQUEST_CODE = 101;
    private static final String TAG = "LocationActivity";
    private static final String PREFS_NAME = "AppPrefs";
    private static final String LANGUAGE_KEY = "app_language";

    private ActivityLocationBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        setAppLocale(getSavedLanguage());
        super.onCreate(savedInstanceState);

        binding = ActivityLocationBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        updateUiState(true, getString(R.string.detecting_location));
        binding.btnNext.setEnabled(false);

        setupClickListeners();
        checkPermissionAndDetectLocation();
    }

    private void setupClickListeners() {
        // Tombol Lanjut
        binding.btnNext.setOnClickListener(v -> {
            navigateToLogin();
        });

        // Tombol Ganti Bahasa
        binding.btnChangeLanguage.setOnClickListener(v -> {
            String currentLang = getSavedLanguage();
            String newLang = "in".equals(currentLang) ? "en" : "in";
            saveLanguage(newLang);
            restartActivity();
        });

        // Tombol Lewati (Skip) - Sesuai dengan layout baru
        binding.txtSkip.setOnClickListener(v -> {
            navigateToLogin();
        });
    }

    private void navigateToLogin() {
        startActivity(new Intent(LocationActivity.this, LoginActivity.class));
        finish();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }

    private void checkPermissionAndDetectLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, LOCATION_REQUEST_CODE);
        } else {
            detectCountryAndSetLocale();
        }
    }

    private void detectCountryAndSetLocale() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            handlePermissionDenied();
            return;
        }

        try {
            LocationManager lm = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
            Location location = lm.getLastKnownLocation(LocationManager.NETWORK_PROVIDER);
            if (location == null) {
                location = lm.getLastKnownLocation(LocationManager.GPS_PROVIDER);
            }

            if (location != null) {
                Geocoder geocoder = new Geocoder(this, Locale.getDefault());
                List<Address> addresses = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1);

                if (addresses != null && !addresses.isEmpty()) {
                    String countryCode = addresses.get(0).getCountryCode();
                    if (countryCode != null && !countryCode.isEmpty()) {
                        String detectedLangCode = "in";
                        if ("US".equalsIgnoreCase(countryCode) || "GB".equalsIgnoreCase(countryCode)) {
                            detectedLangCode = "en";
                        }

                        if (!getSavedLanguage().equals(detectedLangCode)) {
                            saveLanguage(detectedLangCode);
                            restartActivity();
                            return;
                        }
                    }
                }
            }
            displayCurrentLocationText();

        } catch (IOException e) {
            Log.e(TAG, "Geocoder error: ", e);
            updateUiState(false, getString(R.string.error_displaying_location));
        } finally {
            binding.btnNext.setEnabled(true);
        }
    }

    private void displayCurrentLocationText() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            updateUiState(false, getString(R.string.location_permission_needed));
            return;
        }
        try {
            LocationManager lm = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
            Location location = lm.getLastKnownLocation(LocationManager.NETWORK_PROVIDER);
            if (location == null) {
                location = lm.getLastKnownLocation(LocationManager.GPS_PROVIDER);
            }

            if (location != null) {
                Locale currentLocale = getResources().getConfiguration().getLocales().get(0);
                Geocoder localizedGeocoder = new Geocoder(this, currentLocale);
                List<Address> addresses = localizedGeocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1);

                if (addresses != null && !addresses.isEmpty()) {
                    String cityName = addresses.get(0).getLocality();
                    String countryName = addresses.get(0).getCountryName();
                    if (cityName == null) cityName = addresses.get(0).getSubAdminArea();

                    if (cityName != null && countryName != null) {
                        updateUiState(false, cityName + ", " + countryName);
                    } else {
                        updateUiState(false, getString(R.string.failed_to_get_location_name));
                    }
                }
            } else {
                updateUiState(false, getString(R.string.cannot_detect_location));
            }
        } catch (Exception e) {
            Log.e(TAG, "Display location error", e);
            updateUiState(false, getString(R.string.error_displaying_location));
        }
    }

    private void updateUiState(boolean isLoading, String message) {
        binding.progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
        binding.txtLocation.setText(message);
    }

    private void handlePermissionDenied() {
        Toast.makeText(this, getString(R.string.location_permission_denied), Toast.LENGTH_SHORT).show();
        updateUiState(false, getString(R.string.location_permission_denied_message));
        binding.btnNext.setEnabled(true);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, R.string.location_permission_granted, Toast.LENGTH_SHORT).show();
                detectCountryAndSetLocale();
            } else {
                handlePermissionDenied();
            }
        }
    }

    private void saveLanguage(String languageCode) {
        SharedPreferences.Editor editor = getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit();
        editor.putString(LANGUAGE_KEY, languageCode);
        editor.apply();
    }

    private String getSavedLanguage() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        return prefs.getString(LANGUAGE_KEY, "in");
    }

    private void setAppLocale(String languageCode) {
        Resources res = getResources();
        DisplayMetrics dm = res.getDisplayMetrics();
        Configuration config = res.getConfiguration();
        Locale locale = new Locale(languageCode.toLowerCase());
        Locale.setDefault(locale);
        config.setLocale(locale);
        res.updateConfiguration(config, dm);
    }

    private void restartActivity() {
        Intent intent = getIntent();
        finish();
        startActivity(intent);
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}
