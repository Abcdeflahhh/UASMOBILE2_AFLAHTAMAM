package com.example.padukamamskieee;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class OrderHistoryActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private LinearLayout emptyView;
    private OrderHistoryAdapter adapter;
    private List<OrderEntity> orderList = new ArrayList<>();
    private OrderDao orderDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_history);

        Toolbar toolbar = findViewById(R.id.toolbarHistory);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> finish());

        recyclerView = findViewById(R.id.orderHistoryRecyclerView);
        emptyView = findViewById(R.id.emptyHistoryView);
        orderDao = AppDatabase.getDatabase(this).orderDao();

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        // Listener untuk Hapus Satuan
        adapter = new OrderHistoryAdapter(orderList, order -> {
            AppDatabase.databaseWriteExecutor.execute(() -> {
                orderDao.delete(order);
            });
            Toast.makeText(this, "Pesanan berhasil dihapus", Toast.LENGTH_SHORT).show();
        });
        
        recyclerView.setAdapter(adapter);

        // Amati data dari database
        orderDao.getAllOrders().observe(this, orders -> {
            if (orders != null && !orders.isEmpty()) {
                orderList.clear();
                orderList.addAll(orders);
                adapter.notifyDataSetChanged();
                recyclerView.setVisibility(View.VISIBLE);
                emptyView.setVisibility(View.GONE);
            } else {
                orderList.clear();
                adapter.notifyDataSetChanged();
                recyclerView.setVisibility(View.GONE);
                emptyView.setVisibility(View.VISIBLE);
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuItem item = menu.add(Menu.NONE, 1, Menu.NONE, "Hapus Semua");
        item.setIcon(android.R.drawable.ic_menu_delete);
        item.setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == 1) {
            showDeleteAllDialog();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void showDeleteAllDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Hapus Semua Riwayat?")
                .setMessage("Apakah Anda yakin ingin menghapus semua riwayat pesanan?")
                .setPositiveButton("Hapus", (dialog, which) -> {
                    AppDatabase.databaseWriteExecutor.execute(() -> {
                        orderDao.deleteAllOrders();
                    });
                    Toast.makeText(this, "Semua riwayat dihapus", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Batal", null)
                .show();
    }
}