package com.example.padukamamskieee;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class OrderHistoryAdapter extends RecyclerView.Adapter<OrderHistoryAdapter.ViewHolder> {

    private List<OrderEntity> orderList;
    private OnOrderDeleteListener deleteListener;

    public interface OnOrderDeleteListener {
        void onOrderDelete(OrderEntity order);
    }

    public OrderHistoryAdapter(List<OrderEntity> orderList, OnOrderDeleteListener deleteListener) {
        this.orderList = orderList;
        this.deleteListener = deleteListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_order_history, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        OrderEntity order = orderList.get(position);
        holder.txtDate.setText(order.getOrderDate());
        holder.txtStatus.setText(order.getStatus());
        holder.txtItems.setText(order.getItemsSummary());

        NumberFormat nf = NumberFormat.getInstance(new Locale("in", "ID"));
        holder.txtTotal.setText("Rp " + nf.format(order.getTotalPrice()));

        // Tombol Hapus Satuan
        holder.btnDelete.setOnClickListener(v -> {
            new AlertDialog.Builder(v.getContext())
                    .setTitle("Hapus Pesanan?")
                    .setMessage("Apakah Anda yakin ingin menghapus pesanan ini dari riwayat?")
                    .setPositiveButton("Hapus", (dialog, which) -> {
                        if (deleteListener != null) {
                            deleteListener.onOrderDelete(order);
                        }
                    })
                    .setNegativeButton("Batal", null)
                    .show();
        });

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), OrderDetailActivity.class);
            intent.putExtra("ORDER_DATE", order.getOrderDate());
            intent.putExtra("TOTAL_PRICE", order.getTotalPrice());
            intent.putExtra("ORDER_STATUS", order.getStatus());
            intent.putExtra("ITEMS_SUMMARY", order.getItemsSummary());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtDate, txtStatus, txtItems, txtTotal;
        ImageView btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtDate = itemView.findViewById(R.id.txtOrderDate);
            txtStatus = itemView.findViewById(R.id.txtOrderStatus);
            txtItems = itemView.findViewById(R.id.txtOrderItems);
            txtTotal = itemView.findViewById(R.id.txtOrderTotalPrice);
            btnDelete = itemView.findViewById(R.id.btnDeleteOrder);
        }
    }
}