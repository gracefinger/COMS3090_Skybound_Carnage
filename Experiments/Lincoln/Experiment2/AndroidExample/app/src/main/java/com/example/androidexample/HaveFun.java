package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HaveFun extends AppCompatActivity {
    private TextView fun; //Used to set Enjoy the Carnage text on screen
    private Button homeBtn; //Used to take user back to home page

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_havefun);

        /* initialize UI elements */
        //num = findViewById(R.id.number);
        //increaseBtn = findViewById(R.id.counter_increase_btn);
        fun = findViewById(R.id.havefun);
        homeBtn = findViewById(R.id.homeBtn);

        fun.setText("ENJOY THE CARNAGE!!!");

        //Intent that leads user from 4th and final activity to home page which is the 1st activity
        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HaveFun.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
}
