package com.example.padukamamskieee;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SearchSuggestionAdapter extends RecyclerView.Adapter<SearchSuggestionAdapter.ViewHolder> {

    private List<Object> suggestions; // Can be String or Product
    private OnSuggestionClickListener listener;

    public interface OnSuggestionClickListener {
        void onSuggestionClick(Object suggestion);
    }

    public SearchSuggestionAdapter(List<Object> suggestions, OnSuggestionClickListener listener) {
        this.suggestions = suggestions;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_search_suggestion, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Object item = suggestions.get(position);

        if (item instanceof String) {
            holder.tvText.setText((String) item);
            holder.ivIcon.setVisibility(View.VISIBLE);
            holder.ivProductImage.setVisibility(View.GONE);
            holder.tvSubtext.setVisibility(View.GONE);
        } else if (item instanceof Product) {
            Product product = (Product) item;
            holder.tvText.setText(product.getName());
            holder.tvSubtext.setText(product.getPrice());
            holder.tvSubtext.setVisibility(View.VISIBLE);
            holder.ivIcon.setVisibility(View.GONE);
            holder.ivProductImage.setVisibility(View.VISIBLE);
            holder.ivProductImage.setImageResource(product.getImageRes());
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSuggestionClick(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return suggestions.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivIcon, ivProductImage;
        TextView tvText, tvSubtext;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivIcon = itemView.findViewById(R.id.suggestionIcon);
            ivProductImage = itemView.findViewById(R.id.suggestionProductImage);
            tvText = itemView.findViewById(R.id.suggestionText);
            tvSubtext = itemView.findViewById(R.id.suggestionSubtext);
        }
    }
}