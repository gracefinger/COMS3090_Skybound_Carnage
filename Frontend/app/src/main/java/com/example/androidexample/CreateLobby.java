package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;

import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Text;

import java.util.HashMap;
import java.util.Map;

public class CreateLobby extends AppCompatActivity{
    private Button backButton;

    private Button generateCodeBtn;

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

    private int code;
    private TextView privateCodeText, lobbyCodeText;

    private String url = "http://coms-309-020.class.las.iastate.edu:8080/getLobby";
    //private String url = "ws://10.0.2.2:8080/getLobby";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.create_lobby);

        spMethodPlayers = findViewById(R.id.spMethodPlayers);
        spMethodPrivatePublic = findViewById(R.id.spMethodPrivPub);
        spMethodTimeLimit = findViewById(R.id.spMethodTimeLimit);
        backButton = findViewById(R.id.backBtn);
        playButton = findViewById(R.id.playBtn);
        generateCodeBtn = findViewById(R.id.generate_code);
        privateCodeText = findViewById(R.id.private_code_text);
        lobbyCodeText = findViewById(R.id.lobbyCode);

        playButton.setVisibility(View.INVISIBLE);
        privateCodeText.setVisibility(View.INVISIBLE);
        lobbyCodeText.setVisibility(View.INVISIBLE);

        //Max player spinner
        String[] methods = new String[]{"2", "3", "4"};
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, methods);
        spMethodPlayers.setAdapter(adapter);
        spMethodPlayers.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener()
        {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                methodPlayers = (String) parent.getItemAtPosition(position);
                if (methodPlayers.equals("2")) playerCount = 2;
                else if (methodPlayers.equals("3")) playerCount = 3;
                else if (methodPlayers.equals("4")) playerCount = 4;
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                methodPlayers = "1";
            }
        });


        //Private vs Public spinner
        String[] methodsPrivPub = new String[]{"Private", "Public"};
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

        //Time Limit Spinner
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



        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CreateLobby.this, JoinOrCreateLobby.class);
                startActivity(intent);
            }
        });

        playButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fromCreate = true;
                Intent intent = new Intent(CreateLobby.this, JoinLobby.class);
                if(!isPublic) {
                    intent.putExtra("LOBBY_CODE", code);
                    intent.putExtra("PLAYER_COUNT", playerCount);
                    intent.putExtra("TIME_LIMIT", timeLimit);
                }
                startActivity(intent);
            }
        });

        generateCodeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(!isPublic) {
                    getCodeRequest();
                    //hard-coded for testing
//                    code = 1234;
//                    privateCodeText.setVisibility(View.VISIBLE);
//                    lobbyCodeText.setText(String.valueOf(code));
//                    lobbyCodeText.setVisibility(View.VISIBLE);
//                    playButton.setVisibility(View.VISIBLE);
                }else{
                    //TODO: public lobby
                }
            }
        });
    }

    private void getCodeRequest(){
        StringRequest stringRequest = new StringRequest(
                Request.Method.GET,
                url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        if(response.equals("Lobby not found")){
                            Log.d("get lobby code error", response);
                        }else {
                            code = Integer.parseInt(response);
                            lobbyCodeText.setText(response);
                            privateCodeText.setVisibility(View.VISIBLE);
                            lobbyCodeText.setVisibility(View.VISIBLE);
                            playButton.setVisibility(View.VISIBLE);
                        }
                    };
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("Error", error.toString());
                    }
                }){

            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap<String, String> headers = new HashMap<String, String>();
                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
                headers.put("Content-Type", "application/json");
                return headers;
            }

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<String, String>();
                params.put("param1", "value1");
                params.put("param2", "value2");
                return params;
            }
        };
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(stringRequest);
    }
}