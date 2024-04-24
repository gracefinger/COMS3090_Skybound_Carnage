package com.example.androidexample;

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

import androidx.appcompat.app.AppCompatActivity;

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
    //URLs
    private String POST_URL = "http://coms-309-020.class.las.iastate.edu:8080/Accounts";
    private String GET_URL = "http://coms-309-020.class.las.iastate.edu:8080/Accounts/User/";

    //UI elements
    public EditText usernameEditText;
    private EditText emailEditText;
    private EditText passwordEditText;
    private EditText confirmEditText;
    private Button loginButton;
    private Button signupButton;
    private Button backButton;
    private Button verifyButton;
    private EditText securityQAnswer;
    public TextView verifiedText;

    //Data
    private boolean isUniqueUsername;
    private String username;
    private String email;
    private String password;
    private String confirm;
    private int question = -1;
    private String answer;
    private JSONObject body = new JSONObject();
    private String method;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.signup);

        // initialize UI elements
        usernameEditText = findViewById(R.id.signup_username_edt);
        emailEditText = findViewById(R.id.signup_email_edt);
        passwordEditText = findViewById(R.id.signup_password_edt);
        confirmEditText = findViewById(R.id.signup_confirm_edt);
        loginButton = findViewById(R.id.signup_login_btn);
        signupButton = findViewById(R.id.signup_signup_btn);
        backButton = findViewById(R.id.signup_back_btn);
        verifyButton = findViewById(R.id.verifyBtn);
        securityQAnswer = findViewById(R.id.question_answer);
        verifiedText = findViewById(R.id.verifiedText);

        Spinner spQuestion = findViewById(R.id.question_spinner);
        String[] classSelect = new String[]{"What was the name of your first pet?", "What is your mother's maiden name?", "How old were you when you became self-aware?"};
        ArrayAdapter<String> adapterClass = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, classSelect);
        spQuestion.setAdapter(adapterClass);
        spQuestion.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                method = (String) parent.getItemAtPosition(position);
                question = position;
                Log.d("question id", String.valueOf(question));
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                method = "What was the name of your first pet?";
                question = -1;
            }
        });

        //only visible once signed up
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Signup.this, Login.class);
                startActivity(intent);
            }
        });

        verifyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                username = usernameEditText.getText().toString();
                makeGETReq();
            }
        });

        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(isUniqueUsername) {
                    if(!securityQAnswer.getText().toString().isEmpty() || question == -1) {
                        username = usernameEditText.getText().toString();
                        email = emailEditText.getText().toString();
                        password = passwordEditText.getText().toString();
                        confirm = confirmEditText.getText().toString();
                        answer = securityQAnswer.getText().toString();
                        if (password.equals(confirm)) {
                            makePOSTReq();
                        } else {
                            Toast.makeText(getApplicationContext(), "Entered password does not match.", Toast.LENGTH_LONG).show();
                        }
                    }else{
                        Toast.makeText(getApplicationContext(), "Please select a security question and provide an answer.", Toast.LENGTH_LONG).show();
                    }
                }else{
                    Toast.makeText(getApplicationContext(), "Please verify your username.", Toast.LENGTH_LONG).show();
                }
            }
        });

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Signup.this, Home.class);
                startActivity(intent);
            }
        });
    }

    /*This request is called on the verify username button pressed
    It checks to make sure that there is no account with this username already existing*/
    private void makeGETReq() {
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET,
                GET_URL + username,
                null, //GET Request has no request body
                new Response.Listener<JSONObject>() {
                    /*Response will either be:
                    {"message":"success"} - meaning the username is unique and account creation can proceed OR
                    {"message":"failure"} - meaning the username is taken and user must use another username */
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        try {
                            String jsonResponse = response.getString("message");
                            if(jsonResponse.equals("success")){
                                isUniqueUsername = true;
                                verifiedText.setVisibility(View.VISIBLE);
                                //Toast.makeText(getApplicationContext(), "Username verified.", Toast.LENGTH_LONG).show();
                            }else{
                                isUniqueUsername = false;
                                Toast.makeText(getApplicationContext(), "Username is unavailable. Please choose another.", Toast.LENGTH_LONG).show();
                            }
                        } catch (JSONException e) {
                            Log.d("GET onResponse", e.toString());
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("GET onError", error.toString());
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
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
    }

    private void makePOSTReq() {
        //create the request body - the account to be added to database
        try {
            body.put("username", username);
            body.put("emailId", email);
            body.put("password", password);
            body.put("question", question);
            body.put("answer", answer);
            body.put("isActive", false);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }

        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.POST,
                POST_URL,
                body,
                new Response.Listener<JSONObject>() {
                    /*Response will either be:
                    {"message":"failure"} - meaning the request body was null,
                        the username is already taken, or the email is already taken OR
                    {"message":"{id}"} - meaning the account was created. Store the ID as
                        a global variable for reference later*/
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        try {
                            String jsonResponse = response.getString("message");
                            if(jsonResponse.equals("failure")){
                                Log.d("Could not create account", response.toString());
                                Toast.makeText(getApplicationContext(), "Account with email already exists.", Toast.LENGTH_LONG).show();
                            }else{
                                Toast.makeText(getApplicationContext(), "Account Created.", Toast.LENGTH_LONG).show();
                                loginButton.setVisibility(View.VISIBLE);
                            }
                        } catch (JSONException e) {
                            Log.d("POST onResponse", e.toString());
                            throw new RuntimeException(e);
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("POST onError", error.toString());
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
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
    }
}