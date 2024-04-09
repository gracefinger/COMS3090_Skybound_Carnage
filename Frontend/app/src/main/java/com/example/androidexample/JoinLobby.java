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

public class JoinLobby extends AppCompatActivity{
    private Button backButton;
    public static Boolean fromJoin; //for keeping track in Lobby class whether the user came from the create lobby or join lobby file
    private Button joinBtn;
    private EditText codeEdtxt;
    private int code;
    private int playerCount;
    private int timeLimit;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.join_lobby);

        backButton = findViewById(R.id.backBtn);
        joinBtn = findViewById(R.id.join_private_lobby_btn);
        codeEdtxt = findViewById(R.id.private_code_editTxt);

        Bundle extras = getIntent().getExtras();
        if(extras != null) {
            code = extras.getInt("LOBBY_CODE");
            playerCount = extras.getInt("PLAYER_COUNT");
            timeLimit = extras.getInt("TIME_LIMIT");
        }

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fromJoin = true;
                Intent intent = new Intent(JoinLobby.this, JoinOrCreateLobby.class);
                startActivity(intent);
            }
        });

        joinBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(codeEdtxt.getText().toString().equals(String.valueOf(code))){
                    Intent intent = new Intent(JoinLobby.this, Lobby.class);
                    intent.putExtra("LOBBY_CODE", code);
                    intent.putExtra("PLAYER_COUNT", playerCount);
                    intent.putExtra("TIME_LIMIT", timeLimit);
                    startActivity(intent);
                }else{
                    Toast.makeText(getApplicationContext(), "Invalid lobby code.", Toast.LENGTH_LONG).show();
                }
            }
        });

    }
}