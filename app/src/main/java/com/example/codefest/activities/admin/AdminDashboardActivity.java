package com.example.codefest.activities.admin;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.codefest.activities.general.CustomToast;
import com.example.codefest.auth.LoginActivity;
import com.example.codefest.databinding.ActivityAdminDashboardBinding;
import com.example.codefest.models.UserStaticModel;

public class AdminDashboardActivity extends AppCompatActivity {

    ActivityAdminDashboardBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAdminDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.tvWelcome.setText("Welcome, " + UserStaticModel.getFirst_name());

        binding.cardManageUsers.setOnClickListener(v ->
                CustomToast.showInfo(this, "Manage Users — Coming soon"));
        binding.cardManageItems.setOnClickListener(v ->
                CustomToast.showInfo(this, "Manage Items — Coming soon"));
        binding.cardPlaceholder3.setOnClickListener(v ->
                CustomToast.showInfo(this, "Coming soon"));
        binding.cardPlaceholder4.setOnClickListener(v ->
                CustomToast.showInfo(this, "Coming soon"));

        binding.btnLogout.setOnClickListener(v -> {
            UserStaticModel.clear();
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}
