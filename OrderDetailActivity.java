package com.example.padukamamskieee;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class OrderDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_detail);

        Toolbar toolbar = findViewById(R.id.toolbarOrderDetail);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> finish());

        // Get data from Intent
        String orderDateStr = getIntent().getStringExtra("ORDER_DATE");
        long totalPrice = getIntent().getLongExtra("TOTAL_PRICE", 0);
        String status = getIntent().getStringExtra("ORDER_STATUS");
        String itemsSummary = getIntent().getStringExtra("ITEMS_SUMMARY");

        TextView tvStatus = findViewById(R.id.detailStatus);
        TextView tvOrderDate = findViewById(R.id.detailOrderDate);
        TextView tvItems = findViewById(R.id.detailItems);
        TextView tvTotal = findViewById(R.id.detailTotal);
        
        TextView tvTimePacked = findViewById(R.id.timePacked);
        TextView tvTimeShipping = findViewById(R.id.timeShipping);
        TextView tvTimeDelivered = findViewById(R.id.timeDelivered);

        tvStatus.setText(status);
        tvOrderDate.setText("Dipesan pada: " + orderDateStr);
        tvItems.setText(itemsSummary);

        NumberFormat nf = NumberFormat.getInstance(new Locale("in", "ID"));
        tvTotal.setText("Rp " + nf.format(totalPrice));

        // Logic for Estimations
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
            Date orderDate = sdf.parse(orderDateStr);
            Calendar cal = Calendar.getInstance();
            cal.setTime(orderDate);

            // 1. Packed: Same day + 2 hours
            tvTimePacked.setText(sdf.format(cal.getTime()) + ", 16:00");

            // 2. Shipping: Next day
            cal.add(Calendar.DAY_OF_YEAR, 1);
            tvTimeShipping.setText("Estimasi: " + sdf.format(cal.getTime()) + ", 09:00");

            // 3. Delivered: +3 days from order
            cal.add(Calendar.DAY_OF_YEAR, 2);
            tvTimeDelivered.setText("Estimasi: " + sdf.format(cal.getTime()) + ", 18:00");

        } catch (Exception e) {
            tvTimePacked.setText(orderDateStr + ", 16:00");
            tvTimeShipping.setText("Estimasi: Besok, 09:00");
            tvTimeDelivered.setText("Estimasi: lusa, 18:00");
        }
    }
}