package com.example.padukamamskieee;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    private List<Product> productList;
    private List<Product> productListFull;
    private OnProductClickListener listener;
    private FavoriteDao favoriteDao;

    public interface OnProductClickListener {
        void onProductClick(Product product);
    }

    public ProductAdapter(List<Product> productList, OnProductClickListener listener) {
        this.productList = productList;
        this.productListFull = new ArrayList<>(productList);
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        favoriteDao = AppDatabase.getDatabase(parent.getContext()).favoriteDao();
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product product = productList.get(position);

        holder.tvName.setText(product.getName());
        holder.tvPrice.setText(product.getPrice());
        holder.tvRating.setText(product.getRating() + " | Terjual " + product.getSalesCount());
        holder.ivImage.setImageResource(product.getImageRes());

        AppDatabase.databaseWriteExecutor.execute(() -> {
            boolean isFav = favoriteDao.isFavorite(product.getName());
            holder.btnFavorite.post(() -> {
                if (isFav) {
                    holder.btnFavorite.setImageResource(android.R.drawable.btn_star_big_on);
                } else {
                    holder.btnFavorite.setImageResource(android.R.drawable.btn_star_big_off);
                }
            });
        });

        holder.btnFavorite.setOnClickListener(v -> {
            AppDatabase.databaseWriteExecutor.execute(() -> {
                if (favoriteDao.isFavorite(product.getName())) {
                    favoriteDao.deleteByName(product.getName());
                    holder.btnFavorite.post(() -> {
                        holder.btnFavorite.setImageResource(android.R.drawable.btn_star_big_off);
                        Toast.makeText(v.getContext(), "Dihapus dari Favorit", Toast.LENGTH_SHORT).show();
                    });
                } else {
                    // UPDATE: Menambahkan parameter lengkap sesuai constructor FavoriteItem yang baru
                    FavoriteItem favItem = new FavoriteItem(
                            product.getName(), 
                            product.getPrice(), 
                            product.getRating(), 
                            product.getImageRes(),
                            product.getPriceLong(),
                            product.getSalesCount(),
                            product.getTimestamp()
                    );
                    favoriteDao.insert(favItem);
                    holder.btnFavorite.post(() -> {
                        holder.btnFavorite.setImageResource(android.R.drawable.btn_star_big_on);
                        Toast.makeText(v.getContext(), "Ditambahkan ke Favorit", Toast.LENGTH_SHORT).show();
                    });
                }
            });
        });

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onProductClick(product);
            }
        });
    }

    @Override
    public int getItemCount() {
        return productList != null ? productList.size() : 0;
    }

    public void filter(String text) {
        productList.clear();
        if (text.isEmpty()) {
            productList.addAll(productListFull);
        } else {
            text = text.toLowerCase();
            for (Product item : productListFull) {
                if (item.getName().toLowerCase().contains(text)) {
                    productList.add(item);
                }
            }
        }
        notifyDataSetChanged();
    }

    public void sort(int type) {
        if (type == 0) { // Terkait (Default)
            productList.clear();
            productList.addAll(productListFull);
        } else if (type == 1) { // Terbaru
            Collections.sort(productList, (p1, p2) -> Long.compare(p2.getTimestamp(), p1.getTimestamp()));
        } else if (type == 2) { // Terlaris
            Collections.sort(productList, (p1, p2) -> Integer.compare(p2.getSalesCount(), p1.getSalesCount()));
        } else if (type == 3) { // Termahal
            Collections.sort(productList, (p1, p2) -> Long.compare(p2.getPriceLong(), p1.getPriceLong()));
        } else if (type == 4) { // Termurah
            Collections.sort(productList, (p1, p2) -> Long.compare(p1.getPriceLong(), p2.getPriceLong()));
        }
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImage;
        ImageButton btnFavorite;
        TextView tvName, tvPrice, tvRating;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivImage = itemView.findViewById(R.id.productImage);
            btnFavorite = itemView.findViewById(R.id.btnFavorite);
            tvName = itemView.findViewById(R.id.productName);
            tvPrice = itemView.findViewById(R.id.productPrice);
            tvRating = itemView.findViewById(R.id.productRating);
        }
    }
}