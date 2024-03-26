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
 * Create Lobby class defines the Create Lobby activity in which a game host creates a new multiplayer game.
 */
public class CreateLobby extends AppCompatActivity{
    private Button backButton;
    private Spinner spMethodPlayers;
    private Spinner spMethodPrivatePublic;
    private Spinner spMethodTimeLimit;

    private String methodPlayers;
    private String methodPrivatePublic;
    private String methodTimeLimit;
    private int playerCount = 0;
    private Boolean isPublic = false;
    private int timeLimit = 0;
    private Button playButton;
    public static Boolean fromCreate; //for Lobby class, to know whether player came from create lobby class or join lobby class

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.create_lobby);

        Spinner spPlayers = findViewById(R.id.spMethodPlayers);
        String[] methods = new String[]{"1", "2", "3", "4"};
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, methods);
        spMethodPlayers.setAdapter(adapter);
        spMethodPlayers.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener()
        {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                methodPlayers = (String) parent.getItemAtPosition(position);
                if (methodPlayers.equals("1")) playerCount = 1;
                else if (methodPlayers.equals("2")) playerCount = 2;
                else if (methodPlayers.equals("3")) playerCount = 3;
                else if (methodPlayers.equals("4")) playerCount = 4;
            }


            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                methodPlayers = "1";
            }
        });




        Spinner spPrivatePublic = findViewById(R.id.spMethodPrivPub);
        String[] methodsPrivPub = new String[]{"Private, Public"};
        ArrayAdapter<String> adapter1 = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, methodsPrivPub);
        spMethodPrivatePublic.setAdapter(adapter1);
        spMethodPrivatePublic.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener()
        {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                methodPrivatePublic = (String) parent.getItemAtPosition(position);
                if (methodPrivatePublic.equals("Private")) isPublic = false;
                else if (methodPrivatePublic.equals("Public")) isPublic = true;
            }


            @Override
            public void onNothingSelected(AdapterView<?> parent) {methodPrivatePublic = "Private";
            }
        });




        Spinner spTimeLimit = findViewById(R.id.spMethodTimeLimit);
        String[] methodsTimeLimit = new String[]{"1 minute", "2 minutes", "5 minutes", "10 minutes"};
        ArrayAdapter<String> adapter2 = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, methodsTimeLimit);
        spMethodTimeLimit.setAdapter(adapter2);
        spMethodTimeLimit.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener()
        {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                methodTimeLimit = (String) parent.getItemAtPosition(position);
                if (methodTimeLimit.equals("1 minute")) timeLimit = 1;
                else if (methodTimeLimit.equals("2 minutes")) timeLimit = 2;
                else if (methodTimeLimit.equals("5 minutes")) timeLimit = 5;
                else if (methodTimeLimit.equals("10 minutes")) timeLimit = 10;
            }


            @Override
            public void onNothingSelected(AdapterView<?> parent) {methodTimeLimit = "5 minute";
            }
        });






        backButton = findViewById(R.id.backBtn);
        playButton = findViewById(R.id.playBtn);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when settings button is pressed, use intent to switch to settings Activity */
                Intent intent = new Intent(CreateLobby.this, CharacterCustomization.class); //WILL END UP BEING GAMEMODE SELECT INSTEAD OF CHARACTER CUSTOMIZATION
                startActivity(intent);
            }
        });

        playButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when settings button is pressed, use intent to switch to settings Activity */
                //WILL GO TO GAME WHEN PRESSED, WILL EDIT LATER
                fromCreate = true;
                Intent intent = new Intent(CreateLobby.this, CharacterCustomization.class); //WILL END UP BEING GAMEMODE SELECT INSTEAD OF CHARACTER CUSTOMIZATION
                startActivity(intent);
            }
        });

    }
}