package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

public class CharacterCustomization extends AppCompatActivity{

    private TextView welcomeText;
    private String method;
    private User user;
    private TextView nameText;
    private Button doneBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.character_customization);

        welcomeText = findViewById(R.id.character_welcome_text);
        nameText = findViewById(R.id.character_name_text);
        doneBtn = findViewById(R.id.doneButton);

        Bundle extras = getIntent().getExtras();
        if(extras != null) {
            user = (User)extras.getSerializable("USER"); //user comes from Login
            nameText.setText(user.getUsername());
        }

        //color spinner
        Spinner spShape = findViewById(R.id.spColor);
        String[] colors = new String[]{"red", "blue", "green"};
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, colors);
        spShape.setAdapter(adapter);
        spShape.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                method = (String) parent.getItemAtPosition(position);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                method = "red";
            }
        });

        /* click listener on done button pressed */
        doneBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when done button is pressed, use intent to switch to Game Mode Select*/
                Intent intent = new Intent(CharacterCustomization.this, GameModeSelect.class);
                startActivity(intent);
            }
        });
    }
}
