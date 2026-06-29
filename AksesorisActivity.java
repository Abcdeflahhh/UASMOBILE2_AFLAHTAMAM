package com.example.padukamamskieee;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class AksesorisActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_aksesoris);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        List<Product> products = new ArrayList<>();
        
        // Menambahkan produk dengan parameter lengkap: name, price, rating, image, priceLong, sales, timestamp
        products.add(new Product("Headset Nirkabel", "Rp 450.000", "4.8", R.drawable.kntd, 450000L, 800, System.currentTimeMillis()));
        products.add(new Product("Powerbank 20k", "Rp 350.000", "4.9", R.drawable.kntd, 350000L, 1200, System.currentTimeMillis() - 10000));
        products.add(new Product("Kabel Type-C", "Rp 45.000", "4.6", R.drawable.kntd, 45000L, 5000, System.currentTimeMillis() - 20000));
        products.add(new Product("Case Silikon", "Rp 25.000", "4.5", R.drawable.kntd, 25000L, 3000, System.currentTimeMillis() - 30000));
        products.add(new Product("Adapter Fast Charge", "Rp 150.000", "4.7", R.drawable.kntd, 150000L, 1500, System.currentTimeMillis() - 40000));
        products.add(new Product("Earphone Kabel", "Rp 75.000", "4.4", R.drawable.kntd, 75000L, 2000, System.currentTimeMillis() - 50000));

        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.setAdapter(new ProductAdapter(products, product -> {
            Intent intent = new Intent(this, ProdukActivity.class);
            intent.putExtra("PRODUCT_NAME", product.getName());
            intent.putExtra("PRODUCT_PRICE", product.getPrice());
            startActivity(intent);
        }));
    }
}