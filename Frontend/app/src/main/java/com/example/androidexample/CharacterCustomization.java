package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import org.w3c.dom.Text;

public class CharacterCustomization extends AppCompatActivity{

    private TextView welcomeText;
    private String username;
    private String method;
    //private TextView nameText;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.character);

        welcomeText = findViewById(R.id.character_welcome_text);
        //nameText = findViewById(R.id.character_name_text);

        Bundle extras = getIntent().getExtras();
        if(extras != null) {
            username = extras.getString("username"); //username comes from Login
            //nameText.setText(username);
        }

        // shapes spinner
        Spinner spShape = findViewById(R.id.spShape);
        String[] shapes = new String[]{"dinosaur", "tiger", "unicorn"};
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, shapes);
        spShape.setAdapter(adapter);
        spShape.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                method = (String) parent.getItemAtPosition(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                method = "dinosaur";
            }
        });
    }
}
