package com.example.padukamamskieee;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class KeranjangActivity extends AppCompatActivity {

    private RecyclerView cartRecyclerView;
    private TextView totalPriceTextView, itemCountTextView;
    private MaterialButton checkoutButton;
    private List<CartItem> cartList = new ArrayList<>();
    private long totalCartPrice = 0;
    private CartAdapter adapter;
    private CartViewModel cartViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_keranjang);

        initViews();
        setupToolbar();
        setupRecyclerView();

        // Inisialisasi ViewModel
        cartViewModel = new ViewModelProvider(this).get(CartViewModel.class);

        // Mengamati perubahan data di Database
        cartViewModel.getAllItems().observe(this, items -> {
            if (items != null) {
                cartList.clear();
                cartList.addAll(items);
                adapter.notifyDataSetChanged();
                updateSummary();
                
                // Jika keranjang kosong, nonaktifkan tombol checkout
                checkoutButton.setEnabled(!items.isEmpty());
            }
        });

        checkoutButton.setOnClickListener(v -> {
            Intent intent = new Intent(KeranjangActivity.this, ConfirmActivity.class);
            intent.putExtra("CART_TOTAL_PRICE", totalCartPrice);
            startActivity(intent);
        });
    }

    private void initViews() {
        cartRecyclerView = findViewById(R.id.cartRecyclerView);
        totalPriceTextView = findViewById(R.id.totalPriceTextView);
        itemCountTextView = findViewById(R.id.itemCountTextView);
        checkoutButton = findViewById(R.id.checkoutButton);
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbarCart);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());
    }

    private void updateSummary() {
        totalCartPrice = 0;
        int totalItems = 0;

        for (CartItem item : cartList) {
            totalCartPrice += (item.getPrice() * item.getQuantity());
            totalItems += item.getQuantity();
        }

        NumberFormat nf = NumberFormat.getInstance(new Locale("in", "ID"));
        totalPriceTextView.setText("Rp " + nf.format(totalCartPrice));
        itemCountTextView.setText(totalItems + " Produk");
    }

    private void setupRecyclerView() {
        cartRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        // Listener untuk tombol +/- dan hapus yang terhubung ke Database
        adapter = new CartAdapter(cartList, new CartAdapter.OnCartItemChangeListener() {
            @Override
            public void onQuantityChanged(CartItem item) {
                cartViewModel.update(item); // Update ke Database
            }

            @Override
            public void onItemDeleted(CartItem item) {
                cartViewModel.delete(item); // Hapus dari Database
            }
        });
        cartRecyclerView.setAdapter(adapter);
    }
}