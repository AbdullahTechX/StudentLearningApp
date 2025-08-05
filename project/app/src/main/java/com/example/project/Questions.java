package com.example.project;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class Questions extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    private Spinner bookSpinner;
    private EditText bookNameEditText;
    private Button viewButton, searchButton;
    private String selectedBookCategory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_questions);

        // Hide the action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        bookSpinner = findViewById(R.id.spinner_book_categories);
        bookNameEditText = findViewById(R.id.Message);
        viewButton = findViewById(R.id.btn_view);
        searchButton = findViewById(R.id.btn_search);

        // Set up the Spinner
        List<String> bookCategories = new ArrayList<>();
        bookCategories.add("Select");
        bookCategories.add("OOPS");
        bookCategories.add("Python");
        bookCategories.add("Medical Sciences");
        bookCategories.add("ICT");
        bookCategories.add("Zoology");
        bookCategories.add("Chemistry");
        // Add your actual book categories here

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, bookCategories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        bookSpinner.setAdapter(adapter);
        bookSpinner.setOnItemSelectedListener(this);

        // Set up the buttons
        viewButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle "View Book" button click
                String selectedCategory = selectedBookCategory;
                if (selectedCategory.equals("Select")) {
                    Toast.makeText(Questions.this, "Please select a book category", Toast.LENGTH_SHORT).show();
                    return;
                }
                String searchQuery = selectedCategory + " books";
                openGoogleSearch(searchQuery);
            }
        });

        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle "Search" button click
                String bookName = bookNameEditText.getText().toString();
                if (bookName.equals(" ")) {
                    Toast.makeText(Questions.this, "Please enter query", Toast.LENGTH_SHORT).show();
                    return;
                }
                String searchQuery = bookName ;
                openGoogleSearch(searchQuery);
            }
        });
    }
    private void openGoogleSearch(String searchQuery)
    {
        String searchUrl = "https://www.google.com/search?q=" + Uri.encode(searchQuery);
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(searchUrl));
        startActivity(intent);
    }


    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        selectedBookCategory = parent.getItemAtPosition(position).toString();
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
        selectedBookCategory = null;
    }
}