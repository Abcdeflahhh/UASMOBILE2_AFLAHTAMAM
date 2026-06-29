package com.example.padukamamskieee;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class CategoryDetailActivity extends AppCompatActivity {

    private RecyclerView productRv;
    private TextView titleTv;
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_detail);

        toolbar = findViewById(R.id.toolbar);
        titleTv = findViewById(R.id.categoryTitle);
        productRv = findViewById(R.id.categoryProductRecyclerView);

        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        toolbar.setNavigationOnClickListener(v -> finish());

        String categoryName = getIntent().getStringExtra("CATEGORY_NAME");
        titleTv.setText(categoryName);

        loadProducts(categoryName);
    }

    private void loadProducts(String category) {
        List<Product> products = new ArrayList<>();
        long now = System.currentTimeMillis();
        
        // Simulasi data berdasarkan kategori dengan parameter lengkap
        if ("Smartphone".equals(category)) {
            products.add(new Product("Smartphone Pro X", "Rp 7.999.000", "4.9", R.drawable.oi1, 7999000L, 1200, now));
            products.add(new Product("Smartphone Lite", "Rp 3.500.000", "4.7", R.drawable.oi1, 3500000L, 500, now - 1000));
        } else if ("Aksesoris".equals(category)) {
            products.add(new Product("Headset Nirkabel", "Rp 450.000", "4.8", R.drawable.kntd, 450000L, 800, now));
            products.add(new Product("Case Silikon", "Rp 50.000", "4.5", R.drawable.kntd, 50000L, 3000, now - 1000));
        } else if ("Pakaian".equals(category)) {
            products.add(new Product("Hoodie Premium", "Rp 325.000", "4.7", R.drawable.kmm, 325000L, 2500, now));
            products.add(new Product("T-Shirt Cotton", "Rp 150.000", "4.6", R.drawable.kmm, 150000L, 1100, now - 1000));
        } else if ("Sepatu".equals(category)) {
            products.add(new Product("Sneakers Sport", "Rp 880.000", "4.9", R.drawable.oioi, 880000L, 150, now));
            products.add(new Product("Sepatu Lari", "Rp 1.200.000", "4.8", R.drawable.oioi, 1200000L, 300, now - 1000));
        }

        productRv.setLayoutManager(new GridLayoutManager(this, 2));
        productRv.setAdapter(new ProductAdapter(products, product -> {
            Intent intent = new Intent(this, ProdukActivity.class);
            intent.putExtra("PRODUCT_NAME", product.getName());
            intent.putExtra("PRODUCT_PRICE", product.getPrice());
            startActivity(intent);
        }));
    }
}