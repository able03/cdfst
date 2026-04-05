package com.example.codefest.adapters;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.codefest.R;
import com.example.codefest.models.ItemModel;

import java.util.ArrayList;

public class ItemAdapter extends RecyclerView.Adapter<ItemAdapter.ViewHolder> {

    private ArrayList<ItemModel> list;

    public ItemAdapter(ArrayList<ItemModel> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.rv_item_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ItemModel model = list.get(position);
        holder.tvItemName.setText(model.getName());
        holder.tvDescription.setText(model.getDescription());
        holder.tvStatus.setText(model.getStatus());
        holder.tvDate.setText(model.getDate_created());

        // Item image
        if (model.getImage() != null && !model.getImage().isEmpty()) {
            try {
                holder.ivItemImage.setImageURI(Uri.parse(model.getImage()));
            } catch (Exception e) {
                holder.ivItemImage.setImageResource(android.R.drawable.ic_menu_gallery);
            }
        }

        // Click listener placeholder
        holder.itemView.setOnClickListener(v -> {
            // TODO: Navigate to item detail activity
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemName, tvDescription, tvStatus, tvDate;
        ImageView ivItemImage;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tvItemName);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            tvDate = itemView.findViewById(R.id.tvDate);
            ivItemImage = itemView.findViewById(R.id.ivItemImage);
        }
    }
}
