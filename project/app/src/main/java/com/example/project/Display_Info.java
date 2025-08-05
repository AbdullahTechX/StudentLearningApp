package com.example.project;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class Display_Info extends AppCompatActivity {

    private TextView textViewName;
    private TextView textViewMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display_info);

        // Hide the action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }


        CardView Books;
        CardView calculation;

        Books = findViewById(R.id.Books1); // Corrected ID
        calculation = findViewById(R.id.calculate); // Corrected ID

        Books.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentBooks = new Intent(Display_Info.this, Questions.class); // Corrected Activity name
                startActivity(intentBooks);
            }
        });

        calculation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentCalculation = new Intent(Display_Info.this, Calulater.class); // Corrected Activity name
                startActivity(intentCalculation);
            }
        });

    }
}