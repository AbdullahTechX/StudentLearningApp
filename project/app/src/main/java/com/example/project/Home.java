package com.example.project;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;

public class Home extends AppCompatActivity {
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu1,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        switch (item.getItemId()){

            case R.id.share:

                String appPackageName = getPackageName();

                // Create an intent to share the app
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_TEXT, "Check out this awesome app! " +
                        "Download it here: " + "https://play.google.com/store/apps/details?id=" + appPackageName); // Replace with your app store link

                // Start the chooser activity to let the user select an app to share with
                startActivity(Intent.createChooser(shareIntent, "Share App"));
                return true;


            case R.id.Developer:
                Intent Develpoer;
                Develpoer = new Intent(Home.this,Developers_Info.class);
                startActivity(Develpoer);
                return true;

            default:
                return super.onOptionsItemSelected(item);
        }

    }

    CardView cardField;
    CardView cardProfile;
    CardView cardEducation;
    CardView cardLogout;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        getSupportActionBar().setTitle("Home");
        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.purple_500)));

        cardField = findViewById(R.id.cardField);
        cardEducation=findViewById(R.id.cardEducation);
        cardLogout=findViewById(R.id.cardLogout);
        cardProfile=findViewById(R.id.cardProfile);


        cardProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
              //  showToast("Profile Clicked");
                Intent cardProfile;
                cardProfile = new Intent(Home.this,Profile.class);
                startActivity(cardProfile);
            }
        });
        cardEducation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent cardEducation;
                cardEducation = new Intent(Home.this,Display_Info.class);
                startActivity(cardEducation);
            }
        });

        cardLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create an AlertDialog.Builder
                AlertDialog.Builder builder = new AlertDialog.Builder(Home.this);

                // Set the title and message
                builder.setTitle("Confirm Logout")
                        .setMessage("Are you sure you want to logout?");

                // Set a positive button to confirm the logout
                builder.setPositiveButton("Logout", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        // 1. Sign out from Firebase
                        FirebaseAuth.getInstance().signOut();

                        // 2. Navigate to login screen and clear activity stack
                        Intent intent = new Intent(Home.this, login.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                        finish();
                    }
                });

                // Set a negative button to cancel the logout
                builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        // User cancelled the dialog
                        dialog.dismiss();
                    }
                });

                // Create and show the AlertDialog
                AlertDialog dialog = builder.create();
                dialog.show();
            }
        });

        cardField.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent cardField;
                cardField = new Intent(Home.this,Explore_Field.class);
                startActivity(cardField);
            }
        });
    }
    private void showToast(String message){
        Toast.makeText(this,message,Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onBackPressed() {

        AlertDialog.Builder alertDialog = new AlertDialog.Builder(Home.this);
        alertDialog.setTitle("Exit App");
        alertDialog.setMessage("Do you want to exit app?");
        alertDialog.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int which) {
                finishAffinity();
            }
        });
        alertDialog.setNegativeButton("No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int which) {
                dialogInterface.dismiss(); // Correctly dismiss the dialog
            }
        });
        alertDialog.show();

    }

}