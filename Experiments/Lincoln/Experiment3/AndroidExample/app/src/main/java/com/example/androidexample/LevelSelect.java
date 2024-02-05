package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class LevelSelect extends AppCompatActivity {

    private TextView showLevel; //Displays text "Starting level?"
    private Button homeButton;  //button for going home
    private EditText levelSelected; //Used to take user input for level they want to jump to
    private Button contButton;  //Used for going to next activity

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_levelselect);             // link to Main activity XML

        /* initialize UI elements */
        showLevel = findViewById(R.id.showLevel);      // link to message textview in the Main activity XML
        homeButton = findViewById(R.id.home_button);    //link to home button through level select xml file
        levelSelected = findViewById(R.id.level_select);    //link to level select text through level select xml file
        contButton = findViewById(R.id.cont);   //link to continue button through level select xml file

       showLevel.setText("Starting level?");

        /* click listener on home button pressed */
        homeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                /* when home button is pressed, use intent to switch to Main Activity which is home screen */
                Intent intent = new Intent(LevelSelect.this, MainActivity.class);
                startActivity(intent);
            }
        });

        /* click listener on continue button pressed */
        contButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                //When continue button pressed, intent activates that takes you to game start activity
                Intent intent = new Intent(LevelSelect.this, GameStart.class);  //Intent created to go from level select activity to game start activity
                String level = levelSelected.getText().toString();  //Gets the level that the user puts into the text box
                intent.putExtra("LEVEL", level);  // key-value to pass to the MainActivity
                startActivity(intent);  // go to MainActivity with the key-value data
            }
        });
    }
}
