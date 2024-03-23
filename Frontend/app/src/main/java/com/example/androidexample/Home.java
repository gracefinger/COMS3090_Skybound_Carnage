package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

/*
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.RequestQueue;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
 */

public class Home extends AppCompatActivity {

    //private TextView messageText;   // define message textview variable
    //private TextView usernameText;  // define username textview variable
    private Button loginButton;     // define login button variable
    private Button signupButton;    // define signup button variable
    private Button settingsButton;  //define settings button variable
    private Button adminButton;//define leaderboard button variable
    private Button testLobbyBtn; //used for testing the chat functionality for demo 3

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.home);             // link to Home XML

        /* initialize UI elements */
        loginButton = findViewById(R.id.main_login_btn);    // link to login button in the Home XML
        signupButton = findViewById(R.id.main_signup_btn);  // link to signup button in the Home XML
        settingsButton = findViewById(R.id.main_settings_btn);      // link to settings button in the Home XML
        adminButton = findViewById(R.id.main_leaderboard_btn);// link to leaderboard button in the Home XML
        testLobbyBtn = findViewById(R.id.test_lobby_chat_btn);



        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                /* when login button is pressed, use intent to switch to Login Activity */
                Intent intent = new Intent(Home.this, Login.class);
                startActivity(intent);
            }
        });

        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                /* when signup button is pressed, use intent to switch to Signup Activity */
                Intent intent = new Intent(Home.this, Signup.class);
                startActivity(intent);
            }
        });

        settingsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when settings button is pressed, use intent to switch to settings Activity */
                Intent intent = new Intent(Home.this, Settings.class);
                startActivity(intent);
            }
        });

        adminButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when leaderboard button is pressed, use intent to switch to leaderboard Activity */
                Intent intent = new Intent(Home.this, Admin.class);
                startActivity(intent);
            }
        });

        testLobbyBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when test Chat button is pressed, use intent to switch to lobby Activity */
                Intent intent = new Intent(Home.this, Lobby.class);
                intent.putExtra("USERNAME", "gracie");  // key-value to pass to the Lobby for testing purposes
                startActivity(intent);
            }
        });
    }
}