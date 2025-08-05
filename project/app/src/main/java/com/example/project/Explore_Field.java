package com.example.project;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;

public class Explore_Field extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explore_field);

        // Hide the action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Find the button by its ID
        Button nextButton = findViewById(R.id.button);

        // Set an OnClickListener for the button
        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Find the RadioGroup by its ID
                RadioGroup radioGroup = findViewById(R.id.radioGroup);

                // Get the ID of the selected RadioButton
                int selectedId = radioGroup.getCheckedRadioButtonId();

                // Check which RadioButton was selected and open corresponding Google search
                String searchQuery = "";
                if (selectedId == R.id.radioButton1) {
                    // User chose IT
                    searchQuery = "learn more about IT";
                } else if (selectedId == R.id.radioButton2) {
                    // User chose Medical
                    searchQuery = "learn more about medical field";
                } else if (selectedId == R.id.radioButton3) {
                    // User chose Business
                    searchQuery = "learn more about business field";
                } else if (selectedId == R.id.radioButton4) {
                    // User chose Other
                    searchQuery = "learn more about other fields";
                } else {
                    // No radio button selected
                    Toast.makeText(Explore_Field.this, "Select One", Toast.LENGTH_SHORT).show();
                    return; // Exit the onClick method if no button is selected
                }

                // Open Google search for the selected field
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/search?q=" + searchQuery));
                startActivity(intent);
            }
        });
    }
}