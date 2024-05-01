package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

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
    //private Button adminButton;//define leaderboard button variable
    private Button leaderboardButton;
    //private Button lobChatButton;
    private Button playBtn;
    private boolean isLoggedIn = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.home);             // link to Home XML

        /* initialize UI elements */
        loginButton = findViewById(R.id.main_login_btn);    // link to login button in the Home XML
        signupButton = findViewById(R.id.main_signup_btn);  // link to signup button in the Home XML
        settingsButton = findViewById(R.id.main_settings_btn);      // link to settings button in the Home XML
        leaderboardButton = findViewById(R.id.main_leaderboard_btn);// link to leaderboard button in the Home XML
        playBtn = findViewById(R.id.HomePlayBtn);
        //lobChatButton = findViewById(R.id.lobChatButton);

        Bundle extras = getIntent().getExtras();
        if(extras != null) {
            isLoggedIn = extras.getBoolean("IS_LOGGED_IN");
            if(isLoggedIn){
                loginButton.setVisibility(View.INVISIBLE);
                signupButton.setVisibility(View.INVISIBLE);
                playBtn.setVisibility(View.VISIBLE);
                leaderboardButton.setVisibility(View.VISIBLE);
                settingsButton.setVisibility(View.VISIBLE);
            }
        }

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home.this, SinglePlayerGameplay.class);
                startActivity(intent);
            }
        });

        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home.this, Signup.class);
                startActivity(intent);
            }
        });

        settingsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home.this, Settings.class);
                startActivity(intent);
            }
        });

        leaderboardButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home.this, Leaderboard.class);
                startActivity(intent);
            }
        });

        playBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home.this, PlayerSelection.class);
                startActivity(intent);
            }
        });

        /* lobbyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Home.this, Lobby.class);
                startActivity(intent);
            }
        }); */
    }
}