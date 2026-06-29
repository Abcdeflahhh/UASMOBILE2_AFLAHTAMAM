package com.example.padukamamskieee;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class SmartphoneActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_smartphone);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        List<Product> products = new ArrayList<>();
        
        // Parameter: name, priceString, rating, imageRes, priceLong, salesCount, timestamp
        products.add(new Product("Smartphone Pro X", "Rp 7.999.000", "4.9", R.drawable.oi1, 7999000L, 1200, System.currentTimeMillis()));
        products.add(new Product("Smartphone Ultra", "Rp 12.500.000", "5.0", R.drawable.oi1, 12500000L, 500, System.currentTimeMillis() - 5000));
        products.add(new Product("Smartphone Lite", "Rp 3.200.000", "4.7", R.drawable.oi1, 3200000L, 3000, System.currentTimeMillis() - 10000));
        products.add(new Product("Smartphone Fold", "Rp 15.999.000", "4.8", R.drawable.oi1, 15999000L, 150, System.currentTimeMillis() - 15000));
        products.add(new Product("Smartphone Gamer Z", "Rp 9.500.000", "4.9", R.drawable.oi1, 9500000L, 800, System.currentTimeMillis() - 20000));
        products.add(new Product("Smartphone Mini", "Rp 2.800.000", "4.5", R.drawable.oi1, 2800000L, 4500, System.currentTimeMillis() - 25000));

        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.setAdapter(new ProductAdapter(products, product -> {
            Intent intent = new Intent(this, ProdukActivity.class);
            intent.putExtra("PRODUCT_NAME", product.getName());
            intent.putExtra("PRODUCT_PRICE", product.getPrice());
            startActivity(intent);
        }));
    }
}