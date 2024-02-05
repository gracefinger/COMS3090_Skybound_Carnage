package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {

    private TextView messageText;     // define message textview variable
    private Button counterButton;     // define counter button variable
    private TextView sky;   //This variable and carn variable used for the "Skybound Carnage" on opening screen
    private TextView carn;  //^^^^^
    private TextView sideText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);             // link to Main activity XML

        /* initialize UI elements */

        sky = findViewById(R.id.skybound);
        carn = findViewById(R.id.carnage);
        messageText = findViewById(R.id.main_msg_txt);      // link to message textview in the Main activity XML
        counterButton = findViewById(R.id.main_counter_btn);// link to counter button in the Main activity XML
        sideText = findViewById(R.id.sideText);

        //Uses a bundle to get the player count, for when it goes back to home screen, outputs prepare...for chaos otherwise
        Bundle extras = getIntent().getExtras();
        if(extras == null) {
            messageText.setText("Prepare...FOR CHAOS!");
        } else {
            String number = extras.getString("NUM");  // this will come from LoginActivity
            messageText.setText("Current player amount: " + number);
        }

        //Uses a bundle to get the difficulty, for when it goes back to home screen, outputs Have fun! otherwise
        Bundle sideExtras = getIntent().getExtras();
        if(sideExtras == null) {
            sideText.setText("Have fun!");
        } else {
            String sideDifficulty = sideExtras.getString("DIFF");  // this will come from LoginActivity
            sideText.setText("Difficulty: " + sideDifficulty);
        }


        /* click listener on counter button pressed */
        counterButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                /* when counter button is pressed, use intent to switch to Counter Activity */
                Intent intent = new Intent(MainActivity.this, CounterActivity.class);
                startActivity(intent);
            }
        });
    }
}