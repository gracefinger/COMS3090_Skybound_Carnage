package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SideActivity extends AppCompatActivity {
    private TextView difficulty; // define number textview variable
    private TextView warning;
    private Button effortlessBtn; // Takes user to another activity
    private Button challengingBtn; // Takes user to another activity
    private Button nightmareBtn; // Takes user to another activity
    private Button homeBtn; // define decrease button variable
    private Button continueBtn; //Button used to take user to next activity/screen
    private String intentText; //String used to keep track of difficulty for passing it back to home screen through an intent

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_side);

        /* initialize UI elements */
        effortlessBtn = findViewById(R.id.effortless);
        challengingBtn = findViewById(R.id.challenging);
        nightmareBtn = findViewById(R.id.nightmare);
        continueBtn = findViewById(R.id.carryon);
        homeBtn = findViewById(R.id.homeBtn);
        difficulty = findViewById(R.id.difficulty);

        //Method to help user select the "Effortless" difficulty
        effortlessBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                difficulty.setText("Effortless");
                intentText = "Effortless";
            }
        });

        //Method to help user select the "Challenging?" difficulty
        challengingBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                difficulty.setText("Challenging?");
                intentText = "Challenging?";
            }
        });

        //Method to help user select the "NIGHTMARE!!!" difficulty
        nightmareBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                difficulty.setText("NIGHTMARE!!!");
                intentText = "NIGHTMARE!!!";
            }
        });

        //Method to help user get to home screen through home button, sends information about difficulty using intent
        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent sideIntent = new Intent(SideActivity.this, MainActivity.class);
                sideIntent.putExtra("DIFF", intentText);  // key-value to pass to the MainActivity
                startActivity(sideIntent);
            }
        });

        //Takes user to next activity which is final "Enjoy the carnage" screen
        continueBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent tempIntent = new Intent(SideActivity.this, HaveFun.class);
                startActivity(tempIntent);
            }
        });
    }
}
