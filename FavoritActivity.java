package com.example.padukamamskieee;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import java.util.List;

public class FavoritActivity extends AppCompatActivity {

    private RecyclerView favoriteRecyclerView;
    private LinearLayout emptyView;
    private List<Product> favoriteList = new ArrayList<>();
    private ProductAdapter adapter;
    private FavoriteDao favoriteDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorit);

        favoriteRecyclerView = findViewById(R.id.favoriteRecyclerView);
        emptyView = findViewById(R.id.emptyView);
        favoriteDao = AppDatabase.getDatabase(this).favoriteDao();

        setupBottomNavigation();
        setupRecyclerView();

        // Mengamati data favorit dari Database
        favoriteDao.getAllFavorites().observe(this, items -> {
            if (items != null && !items.isEmpty()) {
                favoriteList.clear();
                for (FavoriteItem item : items) {
                    // Update dengan parameter lengkap: name, priceString, rating, imageRes, priceLong, sales, timestamp
                    favoriteList.add(new Product(item.getName(), item.getPrice(), item.getRating(), 
                        item.getImageRes(), item.getPriceLong(), item.getSalesCount(), item.getTimestamp()));
                }
                adapter.notifyDataSetChanged();
                favoriteRecyclerView.setVisibility(View.VISIBLE);
                emptyView.setVisibility(View.GONE);
            } else {
                favoriteList.clear();
                adapter.notifyDataSetChanged();
                favoriteRecyclerView.setVisibility(View.GONE);
                emptyView.setVisibility(View.VISIBLE);
            }
        });
    }

    private void setupRecyclerView() {
        favoriteRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        adapter = new ProductAdapter(favoriteList, product -> {
            Intent intent = new Intent(this, ProdukActivity.class);
            intent.putExtra("PRODUCT_NAME", product.getName());
            intent.putExtra("PRODUCT_PRICE", product.getPrice());
            startActivity(intent);
        });
        favoriteRecyclerView.setAdapter(adapter);
    }

    private void setupBottomNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setSelectedItemId(R.id.nav_wishlist);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                startActivity(new Intent(this, HomeActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            } else if (id == R.id.nav_wishlist) {
                return true;
            } else if (id == R.id.nav_orders) {
                startActivity(new Intent(this, KeranjangActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            }
            return false;
        });
    }
}