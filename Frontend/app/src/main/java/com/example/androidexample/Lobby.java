package com.example.androidexample;

import static com.example.androidexample.CreateLobby.fromCreate;
import static com.example.androidexample.JoinLobby.fromJoin;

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

public class Lobby extends AppCompatActivity{
    private Button backButton;
    private Button playButton;
    private Button lobbyChatButton;

    private TextView player1Name, player1Status;
    private TextView player2Name, player2Status;
    private TextView player3Name, player3Status;
    private TextView player4Name, player4Status;

    private String[] player_array;
    private String[] status_array;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lobby);

        backButton = findViewById(R.id.backBtn);
        playButton = findViewById(R.id.playBtn);
        lobbyChatButton = findViewById(R.id.LobbyChatButton);

        player1Name = findViewById(R.id.Name1);
        player2Name = findViewById(R.id.Name2);
        player3Name = findViewById(R.id.Name3);
        player4Name = findViewById(R.id.Name4);

        player1Status = findViewById(R.id.is1Ready);
        player2Status = findViewById(R.id.is2Ready);
        player3Status = findViewById(R.id.is3Ready);
        player4Status = findViewById(R.id.is4Ready);

        Bundle extras = getIntent().getExtras();
        if(extras != null) {
            player_array = extras.getStringArray("PLAYER_ARRAY"); //link player array from chat to lobby
            status_array = extras.getStringArray("STATUS_ARRAY"); //link status array from chat to lobby

            player1Name.setText(player_array[0]);
            player2Name.setText(player_array[1]);
            player3Name.setText(player_array[2]);
            player4Name.setText(player_array[3]);

            player1Status.setText(status_array[0]);
            player2Status.setText(status_array[1]);
            player3Status.setText(status_array[2]);
            player4Status.setText(status_array[3]);
        }else{
            Toast.makeText(getApplicationContext(), "Enter Lobby Chat to Ready Up!", Toast.LENGTH_LONG).show();
        }

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when settings button is pressed, use intent to switch to settings Activity */
                if (fromJoin) {
                    Intent intent = new Intent(Lobby.this, JoinLobby.class);
                    startActivity(intent);
                } else if (fromCreate) {
                    Intent intent = new Intent(Lobby.this, CreateLobby.class);
                    startActivity(intent);
                }
            }
        });

        playButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when settings button is pressed, use intent to switch to settings Activity */
                //Will go to gameplay eventually, nowhere for now
            }
        });

        lobbyChatButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when settings button is pressed, use intent to switch to settings Activity */
                Intent intent = new Intent(Lobby.this, LobbyChat.class);
                startActivity(intent);
            }
        });

    }
}