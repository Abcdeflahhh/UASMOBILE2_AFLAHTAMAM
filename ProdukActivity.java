package com.example.padukamamskieee;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.button.MaterialButton;

public class ProdukActivity extends AppCompatActivity {

    private ImageView productImageView;
    private TextView productNameTextView, productPriceTextView, tvQuantity;
    private Spinner variantSpinner;
    private ImageButton btnPlus, btnMinus;
    private MaterialButton addToCartButton;
    private int quantity = 1;
    private CartViewModel cartViewModel;
    private int currentImageRes = R.drawable.product_image_placeholder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_produk);

        cartViewModel = new ViewModelProvider(this).get(CartViewModel.class);

        initViews();
        setupToolbar();
        setupVariantSpinner();
        loadProductData();

        btnPlus.setOnClickListener(v -> {
            quantity++;
            tvQuantity.setText(String.valueOf(quantity));
        });

        btnMinus.setOnClickListener(v -> {
            if (quantity > 1) {
                quantity--;
                tvQuantity.setText(String.valueOf(quantity));
            }
        });

        addToCartButton.setOnClickListener(v -> {
            String selectedVariant = variantSpinner.getSelectedItem().toString();
            String productName = productNameTextView.getText().toString();
            String priceString = productPriceTextView.getText().toString().replaceAll("[^0-9]", "");
            long price = Long.parseLong(priceString);
            
            CartItem item = new CartItem(productName, "Varian: " + selectedVariant, price, quantity, currentImageRes);
            cartViewModel.insert(item);
            
            Toast.makeText(this, "Berhasil ditambahkan ke keranjang!", Toast.LENGTH_SHORT).show();
            finish(); 
        });
    }

    private void initViews() {
        productImageView = findViewById(R.id.productImageView);
        productNameTextView = findViewById(R.id.productNameTextView);
        productPriceTextView = findViewById(R.id.productPriceTextView);
        variantSpinner = findViewById(R.id.variantSpinner);
        tvQuantity = findViewById(R.id.tvQuantity);
        btnPlus = findViewById(R.id.btnPlus);
        btnMinus = findViewById(R.id.btnMinus);
        addToCartButton = findViewById(R.id.addToCartButton);
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());
    }

    private void setupVariantSpinner() {
        String[] variants = {"Default", "Warna Hitam", "Warna Putih", "Premium Edition"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, variants);
        variantSpinner.setAdapter(adapter);
    }

    private void loadProductData() {
        String name = getIntent().getStringExtra("PRODUCT_NAME");
        String price = getIntent().getStringExtra("PRODUCT_PRICE");

        if (name != null) productNameTextView.setText(name);
        if (price != null) productPriceTextView.setText(price);
        
        // Simulasi gambar yang sesuai jika dari kategori
        if (name != null) {
            if (name.contains("Smartphone")) currentImageRes = R.drawable.oi1;
            else if (name.contains("Headset")) currentImageRes = R.drawable.kntd;
            else if (name.contains("Hoodie") || name.contains("Kaos")) currentImageRes = R.drawable.kmm;
            else if (name.contains("Sneakers") || name.contains("Sepatu")) currentImageRes = R.drawable.oioi;
            productImageView.setImageResource(currentImageRes);
        }
    }
}