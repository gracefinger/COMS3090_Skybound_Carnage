package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import org.w3c.dom.Text;

public class CharacterCustomization extends AppCompatActivity{

    private TextView welcomeText;
    private String username;
    private TextView nameText;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.character);

        welcomeText = findViewById(R.id.character_welcome_text);
        nameText = findViewById(R.id.character_name_text);

        Bundle extras = getIntent().getExtras();
        if(extras != null) {
            username = extras.getString("USERNAME"); //username comes from Login
            nameText.setText(username);
        }
    }
}
