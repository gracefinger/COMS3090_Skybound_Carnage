package com.example.androidexample;

import static java.lang.String.format;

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


    private String POST_URL = "http://coms-309-020.class.las.iastate.edu:8080/Accounts/"; //create account endpoint
    private String GET_URL = "http://coms-309-020.class.las.iastate.edu:8080/Accounts/User/"; //GET request endpoint requires username to be added

    //for debugging: Postman
    private String postmanPOST_URL = "https://0b131820-0755-411b-994c-9a264717f15f.mock.pstmn.io/Accounts/";
    private String postmanGET_URL = "https://0b131820-0755-411b-994c-9a264717f15f.mock.pstmn.io/Accounts/User/"; //need to add username

    private EditText usernameEditText;
    private EditText emailEditText;
    private EditText passwordEditText;
    private EditText confirmEditText;
    private Button loginButton;
    private Button signupButton;
    private Button backButton;
    private Button verifyButton;

    public static int GlobalAccId;

    private boolean uniqueUsername;
    private String username;
    private String email;
    private String password;
    private String confirm;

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
                String get = GET_URL + username;
                //String get = postmanGET_URL + username;
                makeGETJsonObjReq(get);
            }
        });

        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(uniqueUsername) {
                    username = usernameEditText.getText().toString();
                    email = emailEditText.getText().toString();
                    password = passwordEditText.getText().toString();
                    confirm = confirmEditText.getText().toString();
                    JSONObject POSTobject = makePOSTString(username, email, password, false);
                    if (password.equals(confirm)) {
                        makePOSTJsonObjReq(POST_URL, POSTobject);
                        //makePOSTJsonObjReq(postmanPOST_URL, POSTobject);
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
                Intent intent = new Intent(Signup.this, Home.class);
                startActivity(intent);
            }
        });
    }

    JSONObject makePOSTString(String username, String email, String password, boolean ifActive) {
        String jsonString = String.format("{\"username\":\"%s\", \"emailId\":\"%s\", \"password\":\"%s\", \"ifActive\":\"%b\"}", username, email, password, ifActive);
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
                            String jsonResponse = response.getString("message");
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
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
    }

    private void makePOSTJsonObjReq(String url, JSONObject requestBody) {
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.POST,
                url,
                requestBody,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        String jsonResponse = response.toString();
                        if(jsonResponse.contains("failure")){
                            Toast.makeText(getApplicationContext(), "Failure to create account.", Toast.LENGTH_LONG).show();
                        }else{
                            String jsonId = null;
                            try {
                                jsonId = response.getString("message");
                            } catch (JSONException e) {
                                throw new RuntimeException(e);
                            }
                            Signup.GlobalAccId = Integer.parseInt(jsonId);
                            Toast.makeText(getApplicationContext(), "Account Created.", Toast.LENGTH_LONG).show();
                            loginButton.setVisibility(View.VISIBLE);
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error", error.toString());
                        //Toast.makeText(getApplicationContext(), "POST Volley Error", Toast.LENGTH_LONG).show();
                        loginButton.setVisibility(View.VISIBLE);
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