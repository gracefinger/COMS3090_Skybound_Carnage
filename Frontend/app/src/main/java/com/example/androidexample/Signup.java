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

import java.util.HashMap;
import java.util.Map;

public class Signup extends AppCompatActivity {

    private static final String URL = "http://coms-309-020.class.las.iastate.edu:8080"; //base server url
    private String POST_URL = "http://coms-309-020.class.las.iastate.edu:8080/Accounts"; //create account endpoint
    private String GET_URL = "http://coms-309-020.class.las.iastate.edu:8080/Accounts/"; //GET request endpoint requires username to be added

    private TextView TopMessage;   //this is the message at the top
    private EditText usernameEditText;  // define username edittext variable
    private EditText emailEditText;     //define email edittext variable
    private EditText passwordEditText;  // define password edittext variable
    private EditText confirmEditText;   // define confirm edittext variable
    private Button loginButton;         // define login button variable
    private Button signupButton;        // define signup button variable
    private Button backButton;          //define back button variable - takes back to Home

    private boolean hasSignedUp = false; //define a boolean to determine if user has signed up yet
    private boolean uniqueUsername = false; //determines if username is unique or not
    private int USER_ID; //unique user id created upon signup

    private String username; //username variable
    private String email;   //email variable
    private String password; //password variable
    private String confirm; //confirm variable

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.signup);

        /* initialize UI elements */
        usernameEditText = findViewById(R.id.signup_username_edt);  // link to username edtext in the Signup activity XML
        emailEditText = findViewById(R.id.signup_email_edt);        //link to email edtext in XML
        passwordEditText = findViewById(R.id.signup_password_edt);  // link to password edtext in the Signup activity XML
        confirmEditText = findViewById(R.id.signup_confirm_edt);    // link to confirm edtext in the Signup activity XML
        loginButton = findViewById(R.id.signup_login_btn);    // link to login button in the Signup activity XML
        signupButton = findViewById(R.id.signup_signup_btn);  // link to signup button in the Signup activity XML
        backButton = findViewById(R.id.signup_back_btn);      //link to back button in the Signup activity XML
        TopMessage = findViewById(R.id.signup_top_message); //link to top message in the XML

        /* click listener on login button pressed */
        //FIXME: make so that button is invisible until user has signed up
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(hasSignedUp) {
                    /* when login button is pressed, use intent to switch to Login Activity */
                    Intent intent = new Intent(Signup.this, Login.class);
                    intent.putExtra("USERNAME", username);  // key-value to pass to the LoginActivity
                    intent.putExtra("PASSWORD", password);  // key-value to pass to the LoginActivity
                    startActivity(intent);  // go to LoginActivity
                }else{
                    TopMessage.setText("You must sign up first.");
                }
            }
        });

        /* click listener on signup button pressed */
        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* grab strings from user inputs */
                username = usernameEditText.getText().toString();
                email = emailEditText.getText().toString();
                password = passwordEditText.getText().toString();
                confirm = confirmEditText.getText().toString();

                //JSONObject GETobject = makeGETString(username);
                JSONObject POSTobject = makePOSTString(username, email, password);

                if (password.equals(confirm)){
                    GET_URL += username;
                    makeGETJsonObjReq(null, GET_URL); //FIXME: GET requests don't need a request body
                    if(uniqueUsername) {
                        Toast.makeText(getApplicationContext(), "Signing up...", Toast.LENGTH_LONG).show();
                        makePOSTJsonObjReq(POSTobject);
                    }else{
                        Toast.makeText(getApplicationContext(), "Account with username already exists.", Toast.LENGTH_LONG).show();
                    }
                }else {
                    Toast.makeText(getApplicationContext(), "Entered password does not match.", Toast.LENGTH_LONG).show();
                }
            }
        });

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when back button is pressed, use intent to switch back to Home*/
                Intent intent = new Intent(Signup.this, Home.class);
                startActivity(intent);  // go to LoginActivity
            }
        });
    }


    JSONObject makeGETString(String username) {
        String jsonString = String.format("{\"username\":\"%s\"}", username);
        JSONObject obj;
        {
            try {
                obj = new JSONObject(jsonString);
                return obj;
            } catch (JSONException err) {
                Log.d("Failure to make JSON obj", err.toString());
                return null;
            }
        }
    }

    /**
     *
     * @param username
     * @param email
     * @param password
     * @return
     */
    JSONObject makePOSTString(String username, String email, String password) {
        String jsonString = String.format("{\"username\":\"%s\", \"emailId\":\"%s\", \"password\":\"%s\"}", username, email, password);
        JSONObject obj;
        {
            try {
                obj = new JSONObject(jsonString);
                return obj;
            } catch (JSONException err) {
                Log.d("Failure to make JSON obj", err.toString());
                return null;
            }
        }
    }

    private void makeGETJsonObjReq(JSONObject obj, String url) {
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET,
                url,
                obj,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        try {
                            // Parse JSON object data
                            String jsonResponse = response.getString("message");
                            //show dialog if post was successful or not
                            Toast.makeText(getApplicationContext(), jsonResponse, Toast.LENGTH_LONG).show();
                            if(jsonResponse.equals("failure")){
                                uniqueUsername = true;
                            }else{
                                uniqueUsername = false;
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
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

    private void makePOSTJsonObjReq(JSONObject obj) {
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.POST,
                POST_URL,
                obj,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        try {
                            // Parse JSON object data
                            String jsonResponse = response.getString("message");
                            //show dialog if post was successful or not
                            Toast.makeText(getApplicationContext(), jsonResponse, Toast.LENGTH_LONG).show();
                            if(jsonResponse.equals("failure")){ //account already exists with username or email
                                hasSignedUp = false;
                            }else{ //acount successfully created, store id to reference later
                                hasSignedUp = true;
                                USER_ID = Integer.parseInt(jsonResponse);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error", error.toString());
                        Toast.makeText(getApplicationContext(), "Volley Error", Toast.LENGTH_LONG).show();
                        hasSignedUp = false;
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