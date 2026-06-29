package com.example.padukamamskieee;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    private RecyclerView categoryRv, productRv, suggestionRv;
    private TextInputEditText searchInput;
    private CardView suggestionCard;
    private ImageView cartIcon, accountIcon;
    private BottomNavigationView bottomNav;
    private ProductAdapter productAdapter;
    private SearchSuggestionAdapter suggestionAdapter;
    private ChipGroup filterChipGroup;

    private List<Product> allProducts = new ArrayList<>();
    private List<Object> currentSuggestions = new ArrayList<>();

    private ViewPager2 bannerViewPager;
    private Handler bannerHandler = new Handler();
    private Runnable bannerRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        initViews();
        initBanner();
        initCategories();
        initProducts();
        initSmartSearch();
        initFilterFeature();
        setupListeners();
    }

    private void initViews() {
        categoryRv = findViewById(R.id.categoryRecyclerView);
        productRv = findViewById(R.id.productRecyclerView);
        suggestionRv = findViewById(R.id.suggestionRecyclerView);
        suggestionCard = findViewById(R.id.searchSuggestionCard);
        searchInput = findViewById(R.id.searchEditText);
        cartIcon = findViewById(R.id.cartIcon);
        accountIcon = findViewById(R.id.accountIcon);
        bottomNav = findViewById(R.id.bottomNavigation);
        bannerViewPager = findViewById(R.id.bannerViewPager);
        filterChipGroup = findViewById(R.id.filterChipGroup);
    }

    private void initSmartSearch() {
        suggestionRv.setLayoutManager(new LinearLayoutManager(this));
        suggestionAdapter = new SearchSuggestionAdapter(currentSuggestions, item -> {
            if (item instanceof String) {
                searchInput.setText((String) item);
                searchInput.setSelection(searchInput.getText().length());
                suggestionCard.setVisibility(View.GONE);
            } else if (item instanceof Product) {
                Product p = (Product) item;
                Intent intent = new Intent(this, ProdukActivity.class);
                intent.putExtra("PRODUCT_NAME", p.getName());
                intent.putExtra("PRODUCT_PRICE", p.getPrice());
                startActivity(intent);
                suggestionCard.setVisibility(View.GONE);
            }
        });
        suggestionRv.setAdapter(suggestionAdapter);

        searchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString().toLowerCase().trim();
                if (query.isEmpty()) {
                    suggestionCard.setVisibility(View.GONE);
                    productAdapter.filter("");
                } else {
                    updateSuggestions(query);
                    productAdapter.filter(query);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Hide suggestions when clicking outside or focus lost
        searchInput.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) suggestionCard.setVisibility(View.GONE);
        });
    }

    private void updateSuggestions(String query) {
        currentSuggestions.clear();
        
        // 1. Tambahkan rekomendasi kata (Pencarian Pintar)
        if ("sepa".startsWith(query)) currentSuggestions.add("Sepatu Lari Pria");
        if ("hp".startsWith(query) || "smart".startsWith(query)) currentSuggestions.add("Smartphone Android Terbaru");
        if ("baju".startsWith(query) || "paka".startsWith(query)) currentSuggestions.add("Pakaian Fashion Korea");

        // 2. Tambahkan Produk Langsung yang cocok
        int matchCount = 0;
        for (Product p : allProducts) {
            if (p.getName().toLowerCase().contains(query)) {
                currentSuggestions.add(p);
                matchCount++;
            }
            if (matchCount >= 3) break; // Batasi 3 produk saja di saran
        }

        // 3. AI Search - Berikan saran kategori jika tidak ada produk yang pas
        if (currentSuggestions.isEmpty()) {
            currentSuggestions.add("Coba cari 'Smartphone' atau 'Sepatu'");
            currentSuggestions.add("AI Recommendation: Produk diskon hari ini");
        }

        suggestionAdapter.notifyDataSetChanged();
        suggestionCard.setVisibility(currentSuggestions.isEmpty() ? View.GONE : View.VISIBLE);
    }

    private void initBanner() {
        List<Integer> banners = new ArrayList<>();
        banners.add(R.drawable.oi1);
        banners.add(R.drawable.oioi);
        banners.add(R.drawable.kmm);

        BannerAdapter adapter = new BannerAdapter(banners);
        bannerViewPager.setAdapter(adapter);

        int middlePosition = Integer.MAX_VALUE / 2;
        middlePosition = middlePosition - (middlePosition % banners.size());
        bannerViewPager.setCurrentItem(middlePosition, false);

        bannerRunnable = new Runnable() {
            @Override
            public void run() {
                int currentItem = bannerViewPager.getCurrentItem();
                bannerViewPager.setCurrentItem(currentItem + 1, true);
                bannerHandler.postDelayed(this, 3000);
            }
        };
        bannerHandler.postDelayed(bannerRunnable, 3000);
    }

    private void initCategories() {
        List<Category> categories = new ArrayList<>();
        categories.add(new Category("Smartphone", R.drawable.oi1));
        categories.add(new Category("Aksesoris", R.drawable.kntd));
        categories.add(new Category("Pakaian", R.drawable.kmm));
        categories.add(new Category("Sepatu", R.drawable.oioi));

        categoryRv.setLayoutManager(new GridLayoutManager(this, 4));
        categoryRv.setAdapter(new CategoryAdapter(categories, category -> {
            Intent intent;
            if ("Smartphone".equals(category.getName())) intent = new Intent(this, SmartphoneActivity.class);
            else if ("Aksesoris".equals(category.getName())) intent = new Intent(this, AksesorisActivity.class);
            else if ("Pakaian".equals(category.getName())) intent = new Intent(this, PakaianActivity.class);
            else if ("Sepatu".equals(category.getName())) intent = new Intent(this, SepatuActivity.class);
            else return;
            startActivity(intent);
        }));
    }

    private void initProducts() {
        allProducts.clear();
        allProducts.add(new Product("Smartphone Pro X", "Rp 7.999.000", "4.9", R.drawable.oi1, 7999000L, 1200, System.currentTimeMillis() - 100000));
        allProducts.add(new Product("Headset Nirkabel", "Rp 450.000", "4.8", R.drawable.kntd, 450000L, 800, System.currentTimeMillis() - 50000));
        allProducts.add(new Product("Hoodie Premium", "Rp 325.000", "4.7", R.drawable.kmm, 325000L, 2500, System.currentTimeMillis() - 200000));
        allProducts.add(new Product("Sneakers Sport", "Rp 880.000", "4.9", R.drawable.oioi, 880000L, 150, System.currentTimeMillis() - 300000));
        allProducts.add(new Product("Smartphone Lite", "Rp 3.500.000", "4.7", R.drawable.oi1, 3500000L, 500, System.currentTimeMillis()));
        allProducts.add(new Product("Sepatu Lari", "Rp 1.200.000", "4.8", R.drawable.oioi, 1200000L, 300, System.currentTimeMillis() - 10000));
        allProducts.add(new Product("Kabel Data Fast", "Rp 85.000", "4.6", R.drawable.kntd, 85000L, 5000, System.currentTimeMillis() - 5000));
        allProducts.add(new Product("T-Shirt Cotton", "Rp 150.000", "4.5", R.drawable.kmm, 150000L, 1100, System.currentTimeMillis() - 80000));

        productRv.setLayoutManager(new GridLayoutManager(this, 2));
        productAdapter = new ProductAdapter(new ArrayList<>(allProducts), product -> {
            Intent intent = new Intent(this, ProdukActivity.class);
            intent.putExtra("PRODUCT_NAME", product.getName());
            intent.putExtra("PRODUCT_PRICE", product.getPrice());
            startActivity(intent);
        });
        productRv.setAdapter(productAdapter);
    }

    private void initFilterFeature() {
        filterChipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) return;
            int id = checkedIds.get(0);
            if (id == R.id.chipRelated) productAdapter.sort(0);
            else if (id == R.id.chipLatest) productAdapter.sort(1);
            else if (id == R.id.chipBestSeller) productAdapter.sort(2);
            else if (id == R.id.chipPriceHigh) productAdapter.sort(3);
            else if (id == R.id.chipPriceLow) productAdapter.sort(4);
        });
    }

    private void setupListeners() {
        cartIcon.setOnClickListener(v -> startActivity(new Intent(this, KeranjangActivity.class)));
        accountIcon.setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) return true;
            if (id == R.id.nav_wishlist) { startActivity(new Intent(this, FavoritActivity.class)); return true; }
            if (id == R.id.nav_orders) { startActivity(new Intent(this, KeranjangActivity.class)); return true; }
            if (id == R.id.nav_profile) { startActivity(new Intent(this, ProfileActivity.class)); return true; }
            return false;
        });
    }

    @Override protected void onPause() { super.onPause(); bannerHandler.removeCallbacks(bannerRunnable); }
    @Override protected void onResume() { super.onResume(); bannerHandler.postDelayed(bannerRunnable, 3000); }
}