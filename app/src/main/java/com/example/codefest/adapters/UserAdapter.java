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
import com.example.codefest.models.UserModel;

import java.util.ArrayList;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.ViewHolder> {

    private ArrayList<UserModel> list;

    public UserAdapter(ArrayList<UserModel> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.rv_user_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        UserModel model = list.get(position);
        holder.tvName.setText(model.getFirst_name() + " " + model.getLast_name());
        holder.tvEmail.setText(model.getEmail());
        holder.tvRole.setText(model.getRole());
        holder.tvStatus.setText(model.getStatus());

        // Status background
        switch (model.getStatus()) {
            case "Active":
                holder.tvStatus.setBackgroundResource(R.drawable.bg_status_active);
                holder.tvStatus.setTextColor(holder.itemView.getContext().getColor(R.color.green));
                break;
            case "Pending":
                holder.tvStatus.setBackgroundResource(R.drawable.bg_status_pending);
                holder.tvStatus.setTextColor(holder.itemView.getContext().getColor(R.color.orange));
                break;
            default:
                holder.tvStatus.setBackgroundResource(R.drawable.bg_status_inactive);
                holder.tvStatus.setTextColor(holder.itemView.getContext().getColor(R.color.red));
                break;
        }

        // Profile image
        if (model.getImage() != null && !model.getImage().isEmpty()) {
            try {
                holder.ivUserImage.setImageURI(Uri.parse(model.getImage()));
                holder.ivUserImage.setPadding(0, 0, 0, 0);
                holder.ivUserImage.setBackground(null);
            } catch (Exception e) {
                holder.ivUserImage.setImageResource(R.drawable.ic_person);
            }
        }

        // Click listener placeholder
        holder.itemView.setOnClickListener(v -> {
            // TODO: Navigate to user detail or edit activity
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvEmail, tvRole, tvStatus;
        ImageView ivUserImage;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvEmail = itemView.findViewById(R.id.tvEmail);
            tvRole = itemView.findViewById(R.id.tvRole);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            ivUserImage = itemView.findViewById(R.id.ivUserImage);
        }
    }
}
