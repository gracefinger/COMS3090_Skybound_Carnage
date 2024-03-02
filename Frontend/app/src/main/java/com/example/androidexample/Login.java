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

    private static final String GET_ACCOUNT = "http://coms-309-020.class.las.iastate.edu:8080/Accounts";

    private EditText usernameEditText;  // define username edittext variable
    private EditText passwordEditText;  // define password edittext variable
    private Button loginButton;         // define login button variable
    private Button signupButton;        // define signup button variable
    private Button backButton;          //define back button variable
    private Button beginButton;
    private String username_data;   //variable to hold the username entered in signup
    private String password_data;   //variable to hold the password entered in signup
    private TextView TopMessage; //variable for the message at the top

    private TextView id, username, email, password;
    private boolean loggedIn = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);            // link to Login activity XML

        /* initialize UI elements */
        usernameEditText = findViewById(R.id.login_username_edt);
        passwordEditText = findViewById(R.id.login_password_edt);
        loginButton = findViewById(R.id.login_login_btn);    // link to login button in the Login activity XML
        signupButton = findViewById(R.id.login_signup_btn);  // link to signup button in the Login activity XML
        backButton = findViewById(R.id.login_back_btn);
        beginButton = findViewById(R.id.login_begin_btn);
        TopMessage = findViewById(R.id.login_top_message); //link to top message in XML
        id = findViewById(R.id.userid);
        username = findViewById(R.id.username);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);

        /* extract data passed into this activity from another activity */
        Bundle extras = getIntent().getExtras();
        if(extras != null) {
            username_data = extras.getString("USERNAME"); //username comes from SignupActivity
            password_data = extras.getString("PASSWORD"); //password comes from SignupActivity
        }else{
            Toast.makeText(getApplicationContext(), "Be sure to signup first", Toast.LENGTH_LONG).show();
        }

        /* click listener on login button pressed */
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* grab strings from user inputs */
                String usernameEntered = usernameEditText.getText().toString();
                String passwordEntered = passwordEditText.getText().toString();

                //check to see if entered user and pass match the extras Bundle data user and pass
                if(usernameEntered.equals(username_data) && passwordEntered.equals(password_data)){
                    //get the user data from database and send it as a bundle to the next activity
                    makeJsonObjReq();
                }else{
                    //if data does not match, user cannot login, so they stay on the login page
                    TopMessage.setText("Incorrect. Please try again.");
                }
            }
        });

        /* click listener on signup button pressed */
        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                /* when signup button is pressed, use intent to switch to Signup Activity */
                Intent intent = new Intent(Login.this, Signup.class);
                startActivity(intent);  // go to SignupActivity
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

        beginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(loggedIn) {
                    /* when begin button is pressed, use intent to switch to Character Customization*/
                    Intent intent = new Intent(Login.this, CharacterCustomization.class);
                    startActivity(intent);  // go to Character Customization
                }else{
                    Toast.makeText(getApplicationContext(), "you are not logged in", Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    private void makeJsonObjReq() {
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET,
                GET_ACCOUNT,
                null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        try {
                            // Parse JSON object data
                            int idX = response.getInt("id");
                            String usernameX = response.getString("username");
                            String emailX = response.getString("emailId");
                            String passwordX = response.getString("password");

                            id.setText(idX);
                            username.setText(usernameX);
                            email.setText(emailX);
                            password.setText(passwordX);

                            loggedIn = true;

                            Toast.makeText(getApplicationContext(), "successful login", Toast.LENGTH_LONG).show();
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(getApplicationContext(), "login failure", Toast.LENGTH_LONG).show();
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