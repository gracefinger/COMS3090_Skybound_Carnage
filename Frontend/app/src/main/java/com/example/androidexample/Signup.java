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

    //for debugging: Postman
    private String postmanURL = "https://0b131820-0755-411b-994c-9a264717f15f.mock.pstmn.io/Accounts";

    private TextView TopMessage;   //this is the message at the top
    private EditText usernameEditText;  // define username edittext variable
    private EditText emailEditText;     //define email edittext variable
    private EditText passwordEditText;  // define password edittext variable
    private EditText confirmEditText;   // define confirm edittext variable
    private Button loginButton;         // define login button variable
    private Button signupButton;        // define signup button variable
    private Button backButton;          //define back button variable - takes back to Home
    private Button verifyButton;

    private boolean hasSignedUp = false; //define a boolean to determine if user has signed up yet
    private boolean uniqueUsername; //determines if username is unique or not
    private int USER_ID; //unique user id created upon signup

    private String username; //username variable
    private String email;   //email variable
    private String password; //password variable
    private String confirm; //confirm variable

    private User user;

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
        verifyButton = findViewById(R.id.verifyBtn);
        TopMessage = findViewById(R.id.signup_top_message); //link to top message in the XML

        /* click listener on login button pressed - button only visible if the user has signed up already*/
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when login button is pressed, use intent to switch to Login Activity */
                Intent intent = new Intent(Signup.this, Login.class);
                //intent.putExtra("USER_ID", user.id);  // key-value to pass to the LoginActivity
                startActivity(intent);  // go to LoginActivity
            }
        });

        /* click listener on verify button pressed*/
        verifyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                username = usernameEditText.getText().toString();
                //GET_URL += username;
                String get = postmanURL + "/" + username;
                //makeGETJsonObjReq(GET_URL);
                makeGETJsonObjReq(get);
            }
        });

        /* click listener on signup button pressed */
        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(uniqueUsername) {
                    /* grab strings from user inputs */
                    username = usernameEditText.getText().toString();
                    email = emailEditText.getText().toString();
                    password = passwordEditText.getText().toString();
                    confirm = confirmEditText.getText().toString();

                    JSONObject POSTobject = makePOSTString(username, email, password);

                    if (password.equals(confirm)) {
                        makePOSTJsonObjReq(POSTobject);
                    } else {
                        Toast.makeText(getApplicationContext(), "Entered password does not match.", Toast.LENGTH_LONG).show();
                    }
                }else{
                    Toast.makeText(getApplicationContext(), "Please verify your username.", Toast.LENGTH_LONG).show();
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
                            // Parse JSON object data
                            String jsonResponse = response.getString("message");
                            //Toast.makeText(getApplicationContext(), jsonResponse, Toast.LENGTH_LONG).show(); //debugging
                            if(jsonResponse.equals("success")){
                                uniqueUsername = true;
                                Toast.makeText(getApplicationContext(), "Username verified.", Toast.LENGTH_LONG).show();
                            }else{
                                uniqueUsername = false;
                                Toast.makeText(getApplicationContext(), "Username is unavailable. Please choose another.", Toast.LENGTH_LONG).show();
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
                        Toast.makeText(getApplicationContext(), "GET Volley Error", Toast.LENGTH_LONG).show();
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
                /*POST_URL*/ postmanURL,
                obj,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        try {
                            // Parse JSON object data
                            String jsonResponse = response.getString("message");
                            if(jsonResponse.equals("failure")){ //account already exists with username or email
                                Toast.makeText(getApplicationContext(), "Failure to create account.", Toast.LENGTH_LONG).show();
                            }else{ //acount successfully created, store id to reference later
                                Toast.makeText(getApplicationContext(), "Account Created.", Toast.LENGTH_LONG).show();
                                loginButton.setVisibility(View.VISIBLE);
                                //USER_ID = Integer.parseInt(jsonResponse);
                                //user = new User(USER_ID);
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
                        Toast.makeText(getApplicationContext(), "POST Volley Error", Toast.LENGTH_LONG).show();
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