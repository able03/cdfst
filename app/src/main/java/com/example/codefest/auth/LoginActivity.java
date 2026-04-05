package com.example.codefest.auth;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.codefest.activities.admin.AdminDashboardActivity;
import com.example.codefest.activities.customer.CustomerDashboardActivity;
import com.example.codefest.activities.general.CustomToast;
import com.example.codefest.activities.staff.StaffDashboardActivity;
import com.example.codefest.databinding.ActivityLoginBinding;
import com.example.codefest.db.DBHelper;
import com.example.codefest.models.UserStaticModel;

public class LoginActivity extends AppCompatActivity {

    ActivityLoginBinding binding;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new DBHelper(this);

        binding.btnLogin.setOnClickListener(v -> login());
        binding.btnRegister.setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
        });
    }

    private void login() {
        String email = binding.etEmail.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            CustomToast.showError(this, "Please fill in all fields");
            return;
        }

        Cursor cursor = dbHelper.getUser(email, password);
        if (cursor.moveToFirst()) {
            String status = cursor.getString(7);
            if (!status.equals("Active")) {
                CustomToast.showWarning(this, "Your account is not yet active");
                cursor.close();
                return;
            }

            new UserStaticModel(
                    cursor.getInt(0), cursor.getString(1), cursor.getString(2),
                    cursor.getString(3), cursor.getString(4), cursor.getString(5),
                    cursor.getString(6), cursor.getString(7), cursor.getString(8));
            cursor.close();

            String role = UserStaticModel.getRole();
            Intent intent;
            switch (role) {
                case "Admin":
                    intent = new Intent(this, AdminDashboardActivity.class);
                    break;
                case "Staff":
                    intent = new Intent(this, StaffDashboardActivity.class);
                    break;
                default:
                    intent = new Intent(this, CustomerDashboardActivity.class);
                    break;
            }
            startActivity(intent);
            finish();
        } else {
            cursor.close();
            CustomToast.showError(this, "Invalid email or password");
        }
    }
}
