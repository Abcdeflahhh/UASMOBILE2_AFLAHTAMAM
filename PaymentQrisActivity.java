package com.example.padukamamskieee;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.button.MaterialButton;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class PaymentQrisActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment_qris);

        Toolbar toolbar = findViewById(R.id.toolbarQris);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> finish());

        MaterialButton btnDownload = findViewById(R.id.btnDownloadQR);
        MaterialButton finishButton = findViewById(R.id.finishQris);

        btnDownload.setOnClickListener(v -> {
            showTopToast("Gambar QRIS berhasil diunduh ke Galeri!");
        });

        CartViewModel cartViewModel = new ViewModelProvider(this).get(CartViewModel.class);
        OrderDao orderDao = AppDatabase.getDatabase(this).orderDao();

        finishButton.setOnClickListener(v -> {
            cartViewModel.getAllItems().observe(this, items -> {
                if (items != null && !items.isEmpty()) {
                    long total = 0;
                    StringBuilder summary = new StringBuilder();
                    for (CartItem item : items) {
                        total += (item.getPrice() * item.getQuantity());
                    }
                    summary.append(items.get(0).getName());
                    if (items.size() > 1) summary.append(", +").append(items.size() - 1).append(" produk lainnya");

                    String date = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(new Date());
                    // STATUS DIUBAH MENJADI BERHASIL
                    OrderEntity order = new OrderEntity(date, total, "Berhasil (QRIS)", summary.toString());
                    
                    AppDatabase.databaseWriteExecutor.execute(() -> {
                        orderDao.insert(order);
                        AppDatabase.getDatabase(this).cartDao().deleteAll();
                    });

                    showTopToast("Pembayaran Berhasil (QRIS)!");

                    Intent intent = new Intent(this, CompleteActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                }
            });
        });
    }

    private void showTopToast(String message) {
        Toast toast = Toast.makeText(this, message, Toast.LENGTH_SHORT);
        toast.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL, 0, 150);
        toast.show();
    }
}