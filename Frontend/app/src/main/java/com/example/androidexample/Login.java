package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Login extends AppCompatActivity {

    private String GET_ACCOUNT = "http://coms-309-020.class.las.iastate.edu:8080/Accounts/"; //add username/password

    private EditText usernameEditText;  // define username edittext variable
    private EditText passwordEditText;  // define password edittext variable
    private Button loginButton;         // define login button variable
    private Button backButton;          //define back button variable
    private TextView TopMessage; //variable for the message at the top
    private boolean loggedIn = false;
    private int USER_ID;
    private User user;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);            // link to Login activity XML

        /* initialize UI elements */
        usernameEditText = findViewById(R.id.login_username_edt);
        passwordEditText = findViewById(R.id.login_password_edt);
        loginButton = findViewById(R.id.login_login_btn);    // link to login button in the Login activity XML
        backButton = findViewById(R.id.login_back_btn);
        TopMessage = findViewById(R.id.login_top_message); //link to top message in XML

//        /* extract data passed into this activity from another activity */
//        Bundle extras = getIntent().getExtras();
//        if(extras != null) {
//            //user = new User(extras.getInt("USER_ID")); //creates new user with id passed in from signup
//        }else{
//            Toast.makeText(getApplicationContext(), "Be sure to signup first", Toast.LENGTH_LONG).show();
//        }

        /* click listener on login button pressed */
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //grab strings from user inputs
                String usernameEntered = usernameEditText.getText().toString();
                String passwordEntered = passwordEditText.getText().toString();
                String url = GET_ACCOUNT + usernameEntered + "/" + passwordEntered;
                //make GET Request of {url}/Accounts/{username}/{password}
                makeGETJsonObjReq(url);
                if(loggedIn){
                    //make user with data
                    user = new User(USER_ID, usernameEntered, passwordEntered);
                    Intent intent = new Intent(Login.this, CharacterCustomization.class);
                    intent.putExtra("USER", user);
                    startActivity(intent);
                }else{
                    Toast.makeText(getApplicationContext(), "Login unsuccessful.", Toast.LENGTH_LONG).show();
                }
            }
        });

        /* click listener on back button pressed */
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when back button is pressed, use intent to switch back to Home*/
                Intent intent = new Intent(Login.this, Home.class);
                startActivity(intent);  // go to Home
            }
        });
    }

    private void makeGETJsonObjReq(String url) {
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        try {
                            String message = response.getString("message");
                            if(message.equals("failure")){
                                Toast.makeText(getApplicationContext(), "Account does not exist.", Toast.LENGTH_LONG).show();
                            }else{
                                USER_ID = Integer.parseInt(message);
                                loggedIn = true;
                                Toast.makeText(getApplicationContext(), "Login successful.", Toast.LENGTH_LONG).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(getApplicationContext(), "Something went wrong.", Toast.LENGTH_LONG).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error", error.toString());
                        Toast.makeText(getApplicationContext(), "Volley Error", Toast.LENGTH_LONG).show();
                    }
                }
        ) {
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

        // Adding request to request queue
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
    }
}