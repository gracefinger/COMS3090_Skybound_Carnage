package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {

    private TextView skyboundText;   // define skybound message
    private TextView carnageText; // define carnage message
    private TextView usernameText;  // define username textview variable
    private Button loginButton;     // define login button variable
    private Button signupButton;    // define signup button variable
    private Button signoutButton;   //For when user enters profile and wants to sign out
    private Button colorSelect; //Used for going to map color wheel
    private Button contButton;  //Used for going to level select page once user has entered their profile

    private Bundle extras; //Stores info from intent that goes from login screen back to the user's home screen

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);             // link to Main activity XML

        /* initialize UI elements */
        skyboundText = findViewById(R.id.Skybound);      // link to message textview in the Main activity XML
        carnageText = findViewById(R.id.Carnage);       //link to the carnage text in XML
        usernameText = findViewById(R.id.main_username_txt);// link to username textview in the Main activity XML
        loginButton = findViewById(R.id.main_login_btn);    // link to login button in the Main activity XML
        signupButton = findViewById(R.id.main_signup_btn);  // link to signup button in the Main activity XML
        signoutButton = findViewById(R.id.main_signout_btn);    //link to the signout text in XML
        colorSelect = findViewById(R.id.color_button);  //link to the color select button in XML
        contButton = findViewById(R.id.cont);   //link to the continue button in XML

        /* extract data passed into this activity from another activity */
        extras = getIntent().getExtras();
        if(extras == null) {
            skyboundText.setText("Skybound");
            carnageText.setText("Carnage");
            usernameText.setVisibility(View.INVISIBLE);      // set username text invisible initially
            signoutButton.setVisibility(View.INVISIBLE);    // set signout button invisible initially
            contButton.setVisibility(View.INVISIBLE);   // set continue button invisible initially
        } else {
            skyboundText.setText("Welcome"); // replaces "skybound" with "Welcome" once user logs in
            carnageText.setText("back!");   // replaces "carnage" with "back!" once user logs in
            usernameText.setText("Hello " + extras.getString("USERNAME") + "!"); // this will come from LoginActivity
            loginButton.setVisibility(View.INVISIBLE);              // set login button invisible
            signupButton.setVisibility(View.INVISIBLE);             // set signup button invisible
            signoutButton.setVisibility(View.VISIBLE);      // set signout button visible
            contButton.setVisibility(View.VISIBLE);     // set continue button visible
            colorSelect.setVisibility(View.INVISIBLE);  //set map color select button invisible
        }

        /* click listener on login button pressed */
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                /* when login button is pressed, use intent to switch to Login Activity */
                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });

        /* click listener on signup button pressed */
        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                /* when signup button is pressed, use intent to switch to Signup Activity */
                Intent intent = new Intent(MainActivity.this, SignupActivity.class);
                startActivity(intent);
            }
        });

        signoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when signout button is pressed, use intent to go back to original homescreen */
                extras = null;
                Intent backToMainIntent = new Intent(MainActivity.this, MainActivity.class);
                startActivity(backToMainIntent);
            }
        });

        colorSelect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when color button is pressed, goes to color wheel screen to select map color */
                Intent backToMainIntent = new Intent(MainActivity.this, ScreenColor.class);
                startActivity(backToMainIntent);
            }
        });

        contButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when continue button is pressed, goes to level select screen */
                extras = null;
                Intent backToMainIntent = new Intent(MainActivity.this, LevelSelect.class);
                startActivity(backToMainIntent);
            }
        });
    }
}