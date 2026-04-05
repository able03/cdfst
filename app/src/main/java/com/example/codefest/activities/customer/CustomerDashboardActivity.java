package com.example.codefest.activities.customer;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.codefest.activities.general.CustomToast;
import com.example.codefest.auth.LoginActivity;
import com.example.codefest.databinding.ActivityCustomerDashboardBinding;
import com.example.codefest.models.UserStaticModel;

public class CustomerDashboardActivity extends AppCompatActivity {

    ActivityCustomerDashboardBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCustomerDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.tvWelcome.setText("Welcome, " + UserStaticModel.getFirst_name());

        binding.cardBrowseItems.setOnClickListener(v ->
                CustomToast.showInfo(this, "Browse Items — Coming soon"));
        binding.cardMyProfile.setOnClickListener(v ->
                CustomToast.showInfo(this, "My Profile — Coming soon"));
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
