package com.example.project;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

public class Developers_Info extends AppCompatActivity {

    private ImageView facebookIcon, linkedinIcon, instagramIcon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_developers_info);

        getSupportActionBar().setTitle("Developers");
        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(getResources().getColor(com.google.android.material.R.color.material_dynamic_primary20)));

        facebookIcon = findViewById(R.id.facebook_icon); // Corrected missing closing parenthesis
        linkedinIcon = findViewById(R.id.linkedin_icon);
        instagramIcon = findViewById(R.id.instagram_icon);

        facebookIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openUrl("https://www.facebook.com/");
            }
        });

        linkedinIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openUrl("https://www.linkedin.com/");
            }
        });

        instagramIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openUrl("https://www.instagram.com/");
            }
        });
    }

    private void openUrl(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse(url));
        startActivity(intent);
    }
}