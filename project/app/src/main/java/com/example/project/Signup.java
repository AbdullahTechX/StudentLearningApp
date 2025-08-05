package com.example.project;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

public class Signup extends AppCompatActivity {

    private EditText usernameInput, emailInput, passwordInput, confirmPasswordInput;
    private Button registerBtn;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // Hide ActionBar
        if (getSupportActionBar() != null) getSupportActionBar().hide();

        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        // Link UI elements
        usernameInput = findViewById(R.id.editTextTextPersonName);
        emailInput = findViewById(R.id.editTextTextPersonName5);
        passwordInput = findViewById(R.id.editTextTextPersonName6);
        confirmPasswordInput = findViewById(R.id.editTextTextPersonName7);
        registerBtn = findViewById(R.id.button);

        // Register button logic
        registerBtn.setOnClickListener(v -> {
            String username = usernameInput.getText().toString().trim();
            String email = emailInput.getText().toString().trim();
            String password = passwordInput.getText().toString().trim();
            String confirmPassword = confirmPasswordInput.getText().toString().trim();

            // Basic validation
            if (TextUtils.isEmpty(username) || TextUtils.isEmpty(email) ||
                    TextUtils.isEmpty(password) || TextUtils.isEmpty(confirmPassword)) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!password.equals(confirmPassword)) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            // Firebase registration
            mAuth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            // Save user info in Realtime Database
                            String uid = mAuth.getCurrentUser().getUid();
                            UserModel user = new UserModel(username, email);
                            FirebaseDatabase.getInstance().getReference("Users")
                                    .child(uid)
                                    .setValue(user)
                                    .addOnSuccessListener(unused -> {
                                        Toast.makeText(this, "Signup successful!", Toast.LENGTH_SHORT).show();
                                        startActivity(new Intent(Signup.this, login.class));
                                        finish();
                                    });
                        } else {
                            String error = task.getException().getMessage();
                            if (error != null && error.contains("The email address is already in use")) {
                                showAlreadyRegisteredDialog();
                            } else {
                                Toast.makeText(this, "Signup Failed: " + error, Toast.LENGTH_LONG).show();
                            }
                        }
                    });
        });
    }

    private void showAlreadyRegisteredDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(Signup.this);
        builder.setTitle("Email Already Registered")
                .setMessage("This email is already registered. Do you want to go to the Login page?")
                .setPositiveButton("Go to Login", (dialog, which) -> {
                    startActivity(new Intent(Signup.this, login.class));
                    finish();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
