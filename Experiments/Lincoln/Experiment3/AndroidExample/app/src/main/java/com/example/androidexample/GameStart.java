package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


public class GameStart extends AppCompatActivity {

    private TextView startingLevel; //Displays "Starting at level: " text
    private String level; //Gets the previous information from the previous activity through an intent
    private Button homeButton; //button for going to home screen
    private String levelText; //Variable used for "Starting at level:"
    private TextView levelNum; //Displays the level number that the user wanted to jump to

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gamestart);             // link to Main activity XML
        startingLevel = findViewById(R.id.starting_level);
        levelNum = findViewById(R.id.level_num);
        homeButton = findViewById(R.id.home_button);

        //Grabs the level number that the user put in the previous activity
        level = getIntent().getStringExtra("LEVEL");

        levelText = "Starting at level: ";


        startingLevel.setText(levelText);   //Sets the "Starting at level: " text
        levelNum.setText(level);    //Sets the level number text

        //Used to go home when the user clicks on the home button
        homeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                /* when home button is pressed, use intent to switch to main Activity which is home screen*/
                Intent intent = new Intent(GameStart.this, MainActivity.class);
                startActivity(intent);
            }
        });

    }
}
