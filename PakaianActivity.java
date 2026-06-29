package com.example.padukamamskieee;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class PakaianActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_pakaian);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        List<Product> products = new ArrayList<>();
        
        products.add(new Product("Hoodie Premium", "Rp 325.000", "4.7", R.drawable.kmm, 325000L, 2500, System.currentTimeMillis()));
        products.add(new Product("T-Shirt Cotton", "Rp 150.000", "4.6", R.drawable.kmm, 150000L, 1100, System.currentTimeMillis() - 5000));
        products.add(new Product("Celana Chino", "Rp 250.000", "4.8", R.drawable.kmm, 250000L, 900, System.currentTimeMillis() - 10000));
        products.add(new Product("Jaket Bomber", "Rp 450.000", "4.9", R.drawable.kmm, 450000L, 400, System.currentTimeMillis() - 15000));
        products.add(new Product("Kemeja Flanel", "Rp 180.000", "4.5", R.drawable.kmm, 180000L, 1500, System.currentTimeMillis() - 20000));
        products.add(new Product("Kaos Polos", "Rp 45.000", "4.4", R.drawable.kmm, 45000L, 10000, System.currentTimeMillis() - 25000));

        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.setAdapter(new ProductAdapter(products, product -> {
            Intent intent = new Intent(this, ProdukActivity.class);
            intent.putExtra("PRODUCT_NAME", product.getName());
            intent.putExtra("PRODUCT_PRICE", product.getPrice());
            startActivity(intent);
        }));
    }
}