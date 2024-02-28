package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;

public class LeaderboardActivity extends AppCompatActivity {

    private TextView Row0Col0; //variable holding text in row 0, column 0 of the grid
    private TextView Row1Col0; //variable holding text in row 1, column 0 of the grid
    private TextView Row2Col0; //variable holding text in row 2, column 0 of the grid
    private TextView Row0Col1; //variable holding text in row 0, column 1 of the grid
    private TextView Row1Col1; //variable holding text in row 1, column 1 of the grid
    private TextView Row2Col1; //variable holding text in row 2, column 1 of the grid
    private TextView Row0Col2; //variable holding text in row 0, column 2 of the grid
    private TextView Row1Col2; //variable holding text in row 1, column 2 of the grid
    private TextView Row2Col2; //variable holding text in row 2, column 2 of the grid
    private TextView Row0Col3; //variable holding text in row 0, column 3 of the grid
    private TextView Row1Col3; //variable holding text in row 1, column 3 of the grid
    private TextView Row2Col3; //variable holding text in row 2, column 3 of the grid

    private TextView rank; //variable holding player's rank
    private TextView name; //variable holding player's name
    private TextView floor; //variable holding player's floor
    private TextView time; //variable holding player's completion time
    private TextView leaderboard; //variable holding leaderboard textview in xml

    private Button backBtn; //Takes user back to main screen

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);


        //Initializing each text block on the grid
        Row0Col0 = findViewById(R.id.Row0Col0);
        Row1Col0 = findViewById(R.id.Row1Col0);
        Row2Col0 = findViewById(R.id.Row2Col0);
        Row0Col1 = findViewById(R.id.Row0Col1);
        Row1Col1 = findViewById(R.id.Row1Col1);
        Row2Col1 = findViewById(R.id.Row2Col1);
        Row0Col2 = findViewById(R.id.Row0Col2);
        Row1Col2 = findViewById(R.id.Row1Col2);
        Row2Col2 = findViewById(R.id.Row2Col2);
        Row0Col3 = findViewById(R.id.Row0Col3);
        Row1Col3 = findViewById(R.id.Row1Col3);
        Row2Col3 = findViewById(R.id.Row2Col3);

        //Initializing the other textview objects
        rank = findViewById(R.id.rank);
        name = findViewById(R.id.name); //link to top message in XML
        floor = findViewById(R.id.floor);
        time = findViewById(R.id.time);
        leaderboard = findViewById(R.id.leaderboard);

        //Button that takes user back to main screen
        backBtn = findViewById(R.id.backBtn);


        //KEEPING THIS FOR NOW BECAUSE WE WILL HAVE TO USE INTENTS TO SWITCH SCREENS
        /* click listener on signup button pressed */
        /*
        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                //when signup button is pressed, use intent to switch to Signup Activity
                Intent intent = new Intent(LoginActivity.this, SignupActivity.class);
                startActivity(intent);  // go to SignupActivity
            }
        });
         */
    }
}