package com.example.androidexample;

import static java.lang.String.format;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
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

public class Login extends AppCompatActivity {

    private String GET_ACCOUNT = "http://coms-309-020.class.las.iastate.edu:8080/Accounts/";
    private String postmanURL = "https://0b131820-0755-411b-994c-9a264717f15f.mock.pstmn.io/Accounts/";

    private EditText usernameEditText;  // define username edittext variable
    private EditText passwordEditText;  // define password edittext variable
    private Button loginButton;         // define login button variable
    private Button backButton;          //define back button variable
    private Button forgotPasswordButton;
    //private int USER_ID;
    //private User user;

    private int id;
    private String username;
    private String emailId;
    private String password;
    private boolean isActive;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);
        usernameEditText = findViewById(R.id.login_username_edt);
        passwordEditText = findViewById(R.id.login_password_edt);
        loginButton = findViewById(R.id.login_login_btn);
        backButton = findViewById(R.id.login_back_btn);
        forgotPasswordButton = findViewById(R.id.forgot_password_btn);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String usernameEntered = usernameEditText.getText().toString();
                String passwordEntered = passwordEditText.getText().toString();
                String url = GET_ACCOUNT + usernameEntered + "/" + passwordEntered;
                //String url = postmanURL + usernameEntered + "/" + passwordEntered;
                makeGETJsonObjReq(url);
            }
        });

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Login.this, Home.class);
                startActivity(intent);
            }
        });

        forgotPasswordButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Login.this, ForgotPassword.class);
                startActivity(intent);
            }
        });
    }

    private JSONObject makePUTObject(int id, String username, String emailId, String password, boolean isActive){
        String jsonString;
        jsonString = format("{\"id\":%d, \"username\":\"%s\", \"emailId\":\"%s\", \"password\":\"%s\", \"isActive\":%b}",id, username, emailId, password, isActive);
        JSONObject obj;
        try{
            obj = new JSONObject(jsonString);
            return obj;
        }catch(JSONException err){
            Log.d("Failure to make JSON obj", err.toString());
            return null;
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
                        Log.d("First GET Volley Response", response.toString());
                        try {
                            String jsonResponse = response.getString("message");
                            if(jsonResponse.equals("failure")){
                                Toast.makeText(getApplicationContext(), "Account does not exist.", Toast.LENGTH_LONG).show();
                            }else{
                                //String url = postmanURL + jsonResponse;
                                String url = GET_ACCOUNT + jsonResponse;
                                makeDataGETRequest(url);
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
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
    }

    private void makeDataGETRequest(String url) {
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("GET Data Volley Response", response.toString());
                        try {
                            id = response.getInt("id");
                            username = response.getString("username");
                            emailId = response.getString("emailId");
                            password = response.getString("password");
                            isActive = response.getBoolean("isActive");
                            String usernameEntered = usernameEditText.getText().toString();
                            String passwordEntered = passwordEditText.getText().toString();
                            if(username.equals(usernameEntered) && password.equals(passwordEntered)) {
                                //make PUT request to set user as active if username and password match
                                //JSONObject object = makePUTObject(id, username, emailId, password, true);
                                JSONObject object = new JSONObject();
                                object.put("id", id);
                                object.put("username", username);
                                object.put("emailId", emailId);
                                object.put("password", password);
                                object.put("isActive", true);
                                //object.put("settings_id", 8);
                                String url = GET_ACCOUNT + id;
                                //String url = postmanURL + id;
                                Log.d("objectb4", object.toString());
                                makePUTJsonObjReq(url, object);
                                //Log.d("objectAfter", object.toString());
                            }else{
                                Log.d("entered data does not match database", response.toString());
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Log.d("Something went wrong", response.toString());
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("Volley Error", error.toString());
                    }
                }
        ){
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

    private void makePUTJsonObjReq(String url, JSONObject body) {
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.PUT,
                url,
                body,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Request body", body.toString());
                        Log.d("PUT Volley Response", response.toString());
//                        try {
//                            //String jsonResponse = response.getString("message");
//                            if(response == null){
//                                Toast.makeText(getApplicationContext(), "Could not set user active.", Toast.LENGTH_LONG).show();
//                            }else{
//                                Intent intent = new Intent(Login.this, CharacterCustomization.class);
//                                startActivity(intent);
//                            }
//                        } catch (JSONException e) {
//                            e.printStackTrace();
//                            Toast.makeText(getApplicationContext(), "Something went wrong.", Toast.LENGTH_LONG).show();
//                        }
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
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
    }
}