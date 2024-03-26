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
 * JoinLobby class defines the JoinLobby activity in which the player joins an already created lobby.
 */
public class JoinLobby extends AppCompatActivity{
    private Button backButton;
    public static Boolean fromJoin; //for keeping track in Lobby class whether the user came from the create lobby or join lobby file

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.join_lobby);

        backButton = findViewById(R.id.backBtn);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when settings button is pressed, use intent to switch to settings Activity */
                fromJoin = true;
                Intent intent = new Intent(JoinLobby.this, CharacterCustomization.class); //WILL END UP BEING GAMEMODE SELECT INSTEAD OF CHARACTER CUSTOMIZATION
                startActivity(intent);
            }
        });

    }
}