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

public class ForgotPassword extends AppCompatActivity{
    //URL declarations
    private String emailGET = "http://coms-309-020.class.las.iastate.edu:8080/Accounts/Email/";
    private String postmanEmailGET_URL = "https://0b131820-0755-411b-994c-9a264717f15f.mock.pstmn.io/Accounts/Email/";

    private String idGET = "http://coms-309-020.class.las.iastate.edu:8080/Accounts/";
    private String postmanIdGET_URL = "https://0b131820-0755-411b-994c-9a264717f15f.mock.pstmn.io/Accounts/";

    private String PUT = "http://coms-309-020.class.las.iastate.edu:8080/Accounts/";
    private String postmanPUT_URL = "https://0b131820-0755-411b-994c-9a264717f15f.mock.pstmn.io/Accounts/";

    //XML Data
    private Button backBtn;
    private Button createNewPasswordBtn;
    private EditText emailEntered;
    private TextView NewPasswordText;
    private EditText passwordEntered;
    private TextView ConfirmPasswordText;
    private EditText confirmEntered;
    private Button setNewPasswordBtn;

    private JSONObject PUTobject;

    private int id;
    private String username;
    private String emailId;
    private String password;
    private boolean isActive;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.forgot_password);

        backBtn = findViewById(R.id.forgot_back_btn);
        createNewPasswordBtn = findViewById(R.id.create_new_password_btn);
        emailEntered = findViewById(R.id.email_editTxt);
        NewPasswordText = findViewById(R.id.new_password_text);
        passwordEntered = findViewById(R.id.password_editTxt);
        ConfirmPasswordText = findViewById(R.id.confirm_pass_text);
        confirmEntered = findViewById(R.id.confirm_password_editTxt);
        setNewPasswordBtn = findViewById(R.id.set_new_password_btn);

        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ForgotPassword.this, Login.class);
                startActivity(intent);
            }
        });

        createNewPasswordBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //String url = postmanEmailGET_URL + emailEntered.getText().toString();
                String url = emailGET + emailEntered.getText().toString();
                makeEmailGETReq(url);
            }
        });

        setNewPasswordBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //check if new password and confirm are equal
                String newPassword = passwordEntered.getText().toString();
                String confirm = confirmEntered.getText().toString();
                if(newPassword.equals(confirm)) {
                    //String url = postmanPUT_URL + id;
                    String url = PUT + id;
                    //PUTobject = makePUTObject(id, username, emailId, newPassword, isActive);
                    JSONObject PUTobject = new JSONObject();
                    try {
                        PUTobject.put("id", id);
                        PUTobject.put("username", username);
                        PUTobject.put("emailId", emailId);
                        PUTobject.put("password", newPassword);
                        PUTobject.put("isActive", isActive);
                        makePUTJsonObjReq(url, PUTobject);
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                }else{
                    Toast.makeText(getApplicationContext(), "Confirm does not match entered password.", Toast.LENGTH_LONG).show();
                }
            }
        });
    }

//    private JSONObject makePUTObject(int id, String username, String emailId, String password, boolean ifActive){
//        String jsonString;
//        jsonString = format("{\"id\":\"%d\", \"username\":\"%s\", \"emailId\":\"%s\", \"password\":\"%s\", \"ifActive\":\"%b\"}"
//                ,id, username, emailId, password, ifActive);
//        JSONObject obj;
//        try{
//            obj = new JSONObject(jsonString);
//            return obj;
//        }catch(JSONException err){
//            Log.d("Failure to make JSON obj", err.toString());
//            return null;
//        }
//    }

    private void makeEmailGETReq(String url) {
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
                            if(jsonResponse.equals("failure")){
                                Toast.makeText(getApplicationContext(), "Account with this email does not exist.", Toast.LENGTH_LONG).show();
                            }else{
                                id = Integer.parseInt(jsonResponse);
                                //String url = postmanIdGET_URL + jsonResponse;
                                String url = idGET + jsonResponse;
                                makeDataGETRequest(url);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(getApplicationContext(), "JSONException", Toast.LENGTH_LONG).show();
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
                        Log.d("Volley Response", response.toString());
                        try {
                            id = response.getInt("id");
                            username = response.getString("username");
                            emailId = response.getString("emailId");
                            password = response.getString("password");
                            isActive = response.getBoolean("isActive");
                            NewPasswordText.setVisibility(View.VISIBLE);
                            passwordEntered.setVisibility(View.VISIBLE);
                            ConfirmPasswordText.setVisibility(View.VISIBLE);
                            confirmEntered.setVisibility(View.VISIBLE);
                            setNewPasswordBtn.setVisibility(View.VISIBLE);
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
                        Log.d("PUT Response", response.toString());
                        Toast.makeText(getApplicationContext(), "Password changed!", Toast.LENGTH_LONG).show();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("Volley Error", error.toString());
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
