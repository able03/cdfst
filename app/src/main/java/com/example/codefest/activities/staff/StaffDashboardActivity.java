package com.example.codefest.activities.staff;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.codefest.activities.general.CustomToast;
import com.example.codefest.auth.LoginActivity;
import com.example.codefest.databinding.ActivityStaffDashboardBinding;
import com.example.codefest.models.UserStaticModel;

public class StaffDashboardActivity extends AppCompatActivity {

    ActivityStaffDashboardBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityStaffDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.tvWelcome.setText("Welcome, " + UserStaticModel.getFirst_name());

        binding.cardManageItems.setOnClickListener(v ->
                CustomToast.showInfo(this, "Manage Items — Coming soon"));
        binding.cardReports.setOnClickListener(v ->
                CustomToast.showInfo(this, "Reports — Coming soon"));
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
