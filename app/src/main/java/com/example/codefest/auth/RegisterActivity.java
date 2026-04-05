package com.example.codefest.auth;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.codefest.activities.general.CustomToast;
import com.example.codefest.databinding.ActivityRegisterBinding;
import com.example.codefest.db.DBHelper;

public class RegisterActivity extends AppCompatActivity {

    ActivityRegisterBinding binding;
    DBHelper dbHelper;
    String profileImageUri = "";

    ActivityResultLauncher<String> imagePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.GetContent(),
            uri -> {
                if (uri != null) {
                    profileImageUri = uri.toString();
                    binding.ibProfileImage.setImageURI(uri);
                    try {
                        getContentResolver().takePersistableUriPermission(uri,
                                Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    } catch (SecurityException e) {
                        // Some providers don't support persistable permissions
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegisterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new DBHelper(this);

        binding.ibProfileImage.setOnClickListener(v -> imagePickerLauncher.launch("image/*"));

        binding.btnRegister.setOnClickListener(v -> register());

        binding.btnLogin.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }

    private void register() {
        String firstName = binding.etFirstName.getText().toString().trim();
        String lastName = binding.etLastName.getText().toString().trim();
        String contact = binding.etContact.getText().toString().trim();
        String email = binding.etEmail.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();
        String confirmPassword = binding.etConfirmPassword.getText().toString().trim();

        if (firstName.isEmpty() || lastName.isEmpty() || contact.isEmpty() ||
                email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            CustomToast.showError(this, "Please fill in all fields");
            return;
        }

        if (!password.equals(confirmPassword)) {
            CustomToast.showError(this, "Passwords do not match");
            return;
        }

        if (dbHelper.checkEmailExists(email)) {
            CustomToast.showError(this, "Email already exists");
            return;
        }

        if (dbHelper.insertUser(firstName, lastName, contact, email, password,
                "Customer", "Pending", profileImageUri)) {
            CustomToast.showSuccess(this, "Registration successful!");
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        } else {
            CustomToast.showError(this, "Registration failed. Please try again.");
        }
    }
}
