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

/**
 * This class defines the Join or Create Lobby activity in which the player chooses whether they would like to join a
 * previously created lobby or create their own.
 */
public class JoinOrCreateLobby extends AppCompatActivity{
    private Button backButton;
    private Button createLobbyButton;
    private Button joinLobbyButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.join_or_create_lobby);

        backButton = findViewById(R.id.backBtn);
        createLobbyButton = findViewById(R.id.CreateLobby);
        joinLobbyButton = findViewById(R.id.JoinLobby);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when settings button is pressed, use intent to switch to settings Activity */
                Intent intent = new Intent(JoinOrCreateLobby.this, CharacterCustomization.class);
                startActivity(intent);
            }
        });

        createLobbyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when settings button is pressed, use intent to switch to settings Activity */
                Intent intent = new Intent(JoinOrCreateLobby.this, CreateLobby.class);
                startActivity(intent);
            }
        });

        joinLobbyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when settings button is pressed, use intent to switch to settings Activity */
                Intent intent = new Intent(JoinOrCreateLobby.this, JoinLobby.class);
                startActivity(intent);
            }
        });

    }
}