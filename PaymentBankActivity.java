package com.example.padukamamskieee;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.button.MaterialButton;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class PaymentBankActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment_bank);

        Toolbar toolbar = findViewById(R.id.toolbarBank);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> finish());

        TextView tvVA = findViewById(R.id.tvVirtualAccount);
        ImageButton btnCopy = findViewById(R.id.btnCopyVA);
        TextView tvTotal = findViewById(R.id.tvTotalPaymentBank);
        MaterialButton finishButton = findViewById(R.id.finishBank);

        long totalAmount = getIntent().getLongExtra("TOTAL_PRICE", 0);
        NumberFormat nf = NumberFormat.getInstance(new Locale("in", "ID"));
        tvTotal.setText("Rp " + nf.format(totalAmount));

        CartViewModel cartViewModel = new ViewModelProvider(this).get(CartViewModel.class);
        OrderDao orderDao = AppDatabase.getDatabase(this).orderDao();

        btnCopy.setOnClickListener(v -> {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("Virtual Account", tvVA.getText().toString());
            clipboard.setPrimaryClip(clip);
            showTopToast("Nomor VA berhasil disalin!");
        });

        finishButton.setOnClickListener(v -> {
            cartViewModel.getAllItems().observe(this, items -> {
                if (items != null && !items.isEmpty()) {
                    StringBuilder summary = new StringBuilder();
                    summary.append(items.get(0).getName());
                    if (items.size() > 1) summary.append(", +").append(items.size() - 1).append(" produk lainnya");

                    String date = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(new Date());
                    // STATUS DIUBAH MENJADI BERHASIL
                    OrderEntity order = new OrderEntity(date, totalAmount, "Berhasil (Transfer Bank)", summary.toString());

                    AppDatabase.databaseWriteExecutor.execute(() -> {
                        orderDao.insert(order);
                        AppDatabase.getDatabase(this).cartDao().deleteAll();
                    });

                    showTopToast("Pembayaran Berhasil (Transfer Bank)!");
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