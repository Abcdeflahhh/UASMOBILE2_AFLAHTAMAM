package com.example.padukamamskieee;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.ArrayAdapter;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ConfirmActivity extends AppCompatActivity {

    private TextInputEditText addressEditText;
    private RadioGroup shippingMethodGroup;
    private Spinner paymentMethodSpinner;
    private TextView finalTotalTextView;
    private MaterialButton placeOrderButton;

    private long basePrice = 0;
    private long shippingCost = 15000;
    private long totalPrice = 0;
    
    private CartViewModel cartViewModel;
    private OrderDao orderDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirm);

        basePrice = getIntent().getLongExtra("CART_TOTAL_PRICE", 0);
        cartViewModel = new ViewModelProvider(this).get(CartViewModel.class);
        orderDao = AppDatabase.getDatabase(this).orderDao();

        initViews();
        setupToolbar();
        setupPaymentSpinner();
        setupShippingLogic();
        calculateFinalTotal();

        placeOrderButton.setOnClickListener(v -> handlePlaceOrder());
    }

    private void initViews() {
        addressEditText = findViewById(R.id.addressEditText);
        shippingMethodGroup = findViewById(R.id.shippingMethodGroup);
        paymentMethodSpinner = findViewById(R.id.paymentMethodSpinner);
        finalTotalTextView = findViewById(R.id.finalTotalTextView);
        placeOrderButton = findViewById(R.id.placeOrderButton);
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbarConfirm);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());
    }

    private void setupPaymentSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.payment_methods_placeholder, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        paymentMethodSpinner.setAdapter(adapter);
    }

    private void setupShippingLogic() {
        shippingMethodGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.standardShipping) {
                shippingCost = 15000;
            } else if (checkedId == R.id.expressShipping) {
                shippingCost = 30000;
            }
            calculateFinalTotal();
        });
    }

    private void calculateFinalTotal() {
        totalPrice = basePrice + shippingCost;
        NumberFormat nf = NumberFormat.getInstance(new Locale("in", "ID"));
        finalTotalTextView.setText("Rp " + nf.format(totalPrice));
    }

    private void showTopToast(String message) {
        Toast toast = Toast.makeText(this, message, Toast.LENGTH_SHORT);
        toast.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL, 0, 150);
        toast.show();
    }

    private void handlePlaceOrder() {
        String address = addressEditText.getText().toString().trim();
        if (address.isEmpty()) {
            addressEditText.setError("Alamat pengiriman tidak boleh kosong!");
            addressEditText.requestFocus();
            return;
        }

        int paymentPosition = paymentMethodSpinner.getSelectedItemPosition();
        if (paymentPosition == 0) {
            Toast.makeText(this, "Pilih metode pembayaran!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (paymentPosition == 1) { // Transfer VA
            Intent intent = new Intent(ConfirmActivity.this, PaymentBankActivity.class);
            intent.putExtra("TOTAL_PRICE", totalPrice);
            startActivity(intent);
        } else if (paymentPosition == 2) { // QRIS
            Intent intent = new Intent(ConfirmActivity.this, PaymentQrisActivity.class);
            intent.putExtra("TOTAL_PRICE", totalPrice);
            startActivity(intent);
        } else { // COD
            saveOrderAndFinish("COD");
        }
    }

    private void saveOrderAndFinish(String method) {
        cartViewModel.getAllItems().observe(this, items -> {
            if (items != null && !items.isEmpty()) {
                StringBuilder summary = new StringBuilder();
                summary.append(items.get(0).getName());
                if (items.size() > 1) summary.append(", +").append(items.size() - 1).append(" produk lainnya");

                String date = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(new Date());
                OrderEntity order = new OrderEntity(date, totalPrice, "Berhasil (" + method + ")", summary.toString());

                AppDatabase.databaseWriteExecutor.execute(() -> {
                    orderDao.insert(order);
                    AppDatabase.getDatabase(this).cartDao().deleteAll();
                });

                showTopToast("Pembayaran Berhasil (" + method + ")!");
                Intent intent = new Intent(this, CompleteActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
            }
        });
    }
}