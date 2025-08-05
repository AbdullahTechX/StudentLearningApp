package com.example.project;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        // Hide the action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Start the login activity after a delay
        new Thread(() -> {
            try {
                Thread.sleep(3000); // Wait for 4 seconds
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                Intent intent = new Intent(MainActivity.this, login.class);
                startActivity(intent);
                finish(); // Close the current activity
            }
        }).start();
    }
}