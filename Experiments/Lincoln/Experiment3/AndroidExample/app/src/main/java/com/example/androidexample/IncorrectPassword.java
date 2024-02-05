package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class IncorrectPassword extends AppCompatActivity {
    private Button backButton;  //Used for going back to login screen

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_incorrectpassword);             // link to Main activity XML

        /* initialize UI elements */
        backButton = findViewById(R.id.back_button);        //link to back button in xml file

        /* click listener on login button pressed */
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                /* when back button is pressed, use intent to switch to Login Activity */
                Intent intent = new Intent(IncorrectPassword.this, LoginActivity.class);
                startActivity(intent);
            }
        });
    }
}
