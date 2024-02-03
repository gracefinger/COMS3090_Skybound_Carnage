package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {

    // define message textview variables
    private TextView messageText1;
    private TextView messageText2;
    private TextView messageText3;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // link to Main activity XML
        setContentView(R.layout.activity_main);

        /* initialize UI elements */
        // link to message textview in the Main activity XML
        messageText1 = findViewById(R.id.main_msg_txt);
        messageText1.setText("Hey there!");

        messageText2 = findViewById(R.id.main_msg_txt2);
        messageText2.setText("How are you?");

        messageText3 = findViewById(R.id.main_msg_txt3);
        messageText3.setText("I hope you have a great day!");
    }
}