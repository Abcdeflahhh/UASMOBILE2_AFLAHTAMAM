package com.example.padukamamskieee;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class SepatuActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_sepatu);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        List<Product> products = new ArrayList<>();
        
        products.add(new Product("Sneakers Sport", "Rp 880.000", "4.9", R.drawable.oioi, 880000L, 150, System.currentTimeMillis()));
        products.add(new Product("Sepatu Lari", "Rp 1.200.000", "4.8", R.drawable.oioi, 1200000L, 300, System.currentTimeMillis() - 5000));
        products.add(new Product("Sepatu Kasual", "Rp 550.000", "4.7", R.drawable.oioi, 550000L, 1200, System.currentTimeMillis() - 10000));
        products.add(new Product("Sepatu Formal", "Rp 950.000", "4.9", R.drawable.oioi, 950000L, 80, System.currentTimeMillis() - 15000));
        products.add(new Product("Sepatu Slip On", "Rp 350.000", "4.6", R.drawable.oioi, 350000L, 2000, System.currentTimeMillis() - 20000));
        products.add(new Product("Sandal Outdoor", "Rp 120.000", "4.5", R.drawable.oioi, 120000L, 5000, System.currentTimeMillis() - 25000));

        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.setAdapter(new ProductAdapter(products, product -> {
            Intent intent = new Intent(this, ProdukActivity.class);
            intent.putExtra("PRODUCT_NAME", product.getName());
            intent.putExtra("PRODUCT_PRICE", product.getPrice());
            startActivity(intent);
        }));
    }
}