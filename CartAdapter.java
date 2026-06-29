package com.example.padukamamskieee;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {

    private List<CartItem> cartItemList;
    private OnCartItemChangeListener listener;

    public interface OnCartItemChangeListener {
        void onQuantityChanged(CartItem item);
        void onItemDeleted(CartItem item);
    }

    public CartAdapter(List<CartItem> cartItemList, OnCartItemChangeListener listener) {
        this.cartItemList = cartItemList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cart_product, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CartItem item = cartItemList.get(position);

        holder.tvProductName.setText(item.getName());
        holder.tvProductVariant.setText(item.getVariant());
        holder.tvQuantity.setText(String.valueOf(item.getQuantity()));
        holder.ivProductImage.setImageResource(item.getImageRes());

        NumberFormat nf = NumberFormat.getInstance(new Locale("in", "ID"));
        holder.tvProductPrice.setText("Rp " + nf.format(item.getPrice()));

        // Tombol Tambah (+)
        holder.btnAdd.setOnClickListener(v -> {
            item.setQuantity(item.getQuantity() + 1);
            if (listener != null) listener.onQuantityChanged(item);
        });

        // Tombol Kurang (-)
        holder.btnMinus.setOnClickListener(v -> {
            if (item.getQuantity() > 1) {
                item.setQuantity(item.getQuantity() - 1);
                if (listener != null) listener.onQuantityChanged(item);
            }
        });

        // Tombol Hapus (Sampah)
        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) listener.onItemDeleted(item);
        });
    }

    @Override
    public int getItemCount() {
        return cartItemList != null ? cartItemList.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivProductImage, btnAdd, btnMinus, btnDelete;
        TextView tvProductName, tvProductVariant, tvProductPrice, tvQuantity;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivProductImage = itemView.findViewById(R.id.imgProductCart);
            tvProductName = itemView.findViewById(R.id.txtProductNameCart);
            tvProductVariant = itemView.findViewById(R.id.txtProductVariantCart);
            tvProductPrice = itemView.findViewById(R.id.txtProductPriceCart);
            tvQuantity = itemView.findViewById(R.id.txtQuantityCart);
            btnAdd = itemView.findViewById(R.id.btnAddCart);
            btnMinus = itemView.findViewById(R.id.btnMinusCart);
            btnDelete = itemView.findViewById(R.id.btnDeleteCart);
        }
    }
}