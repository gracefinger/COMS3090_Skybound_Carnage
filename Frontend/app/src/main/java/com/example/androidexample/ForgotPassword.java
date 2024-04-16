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
    //URLs
    private String emailGET = "http://coms-309-020.class.las.iastate.edu:8080/Accounts/Email/";
    private String idGET = "http://coms-309-020.class.las.iastate.edu:8080/Accounts/";
    private String PUT = "http://coms-309-020.class.las.iastate.edu:8080/Accounts/";

    //UI elements
    private Button backBtn;
    private Button createNewPasswordBtn;
    private EditText emailEntered;
    private TextView NewPasswordText;
    private EditText passwordEntered;
    private TextView ConfirmPasswordText;
    private EditText confirmEntered;
    private Button setNewPasswordBtn;
    private TextView securityQuestionText;
    private TextView questionFromData;
    private TextView answerText;
    private EditText answerEntered;

    //Data
    private int id;
    private String username;
    private String emailId;
    private String password;
    private int question = -1;
    private String questionString;
    private String answer;
    private boolean isActive;
    private JSONObject PUTobject = new JSONObject();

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
        securityQuestionText = findViewById(R.id.security_Q_text);
        questionFromData = findViewById(R.id.question_from_data);
        answerText = findViewById(R.id.answer_text);
        answerEntered = findViewById(R.id.entered_answer);

        NewPasswordText.setVisibility(View.INVISIBLE);
        passwordEntered.setVisibility(View.INVISIBLE);
        ConfirmPasswordText.setVisibility(View.INVISIBLE);
        confirmEntered.setVisibility(View.INVISIBLE);
        setNewPasswordBtn.setVisibility(View.INVISIBLE);
        securityQuestionText.setVisibility(View.INVISIBLE);
        questionFromData.setVisibility(View.INVISIBLE);
        answerText.setVisibility(View.INVISIBLE);
        answerEntered.setVisibility(View.INVISIBLE);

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
                makeEmailGETReq();
            }
        });

        setNewPasswordBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //check if new password and confirm are equal
                String newPassword = passwordEntered.getText().toString();
                String confirm = confirmEntered.getText().toString();
                String enteredAnswer = answerEntered.getText().toString();
                if(enteredAnswer.equals(answer)) {
                    if (newPassword.equals(confirm)) {
                        if (!newPassword.equals(password)) {
                            try {
                                PUTobject.put("id", id);
                                PUTobject.put("username", username);
                                PUTobject.put("emailId", emailId);
                                PUTobject.put("password", newPassword);
                                PUTobject.put("question", question);
                                PUTobject.put("answer", answer);
                                PUTobject.put("isActive", isActive);
                                makePUTJsonObjReq();
                            } catch (JSONException e) {
                                throw new RuntimeException(e);
                            }
                        } else {
                            Toast.makeText(getApplicationContext(), "New password cannot be same as old password.", Toast.LENGTH_LONG).show();
                        }
                    } else {
                        Toast.makeText(getApplicationContext(), "Confirm does not match entered password.", Toast.LENGTH_LONG).show();
                    }
                }else{
                    Toast.makeText(getApplicationContext(), "Answer to security question is incorrect.", Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    /*This request confirms that there exists an account tied to the given email*/
    private void makeEmailGETReq() {
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET,
                emailGET + emailEntered.getText().toString(),
                null, //GET request does not have request body
                new Response.Listener<JSONObject>() {
                    /*Response will either be:
                        {"message":"failure"} - meaning there is not an account with this email OR
                        {"message":"{id}"} - meaning there exists an account with this email*/
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("GET Response", response.toString());
                        try {
                            String jsonResponse = response.getString("message");
                            if(jsonResponse.equals("failure")){
                                Toast.makeText(getApplicationContext(), "Account with this email does not exist.", Toast.LENGTH_LONG).show();
                            }else{
                                id = Integer.parseInt(jsonResponse);
                                makeDataGETRequest();
                            }
                        } catch (JSONException e) {
                            Log.d("Email GET onError", e.toString());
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
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
    }

    /* This GET request stores the given user's data so that the PUT request can change the password to what they entered */
    private void makeDataGETRequest() {
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET,
                idGET + id,
                null, //GET request does not have a request body
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        //returns account with provided id
                        Log.d("GET Data response", response.toString());
                        try {
                            id = response.getInt("id");
                            username = response.getString("username");
                            emailId = response.getString("emailId");
                            password = response.getString("password");
                            question = response.getInt("question");
                            answer = response.getString("answer");
                            isActive = response.getBoolean("isActive");

                            switch (question){
                                case 1: questionString = "What was the name of your first pet?";
                                        break;
                                case 2: questionString = "What is your mother's maiden name?";
                                        break;
                                case 3: questionString = "How old were you when you became self-aware?";
                                        break;
                                default: questionString = "Uh oh...";
                            }

                            questionFromData.setText(questionString);

                            NewPasswordText.setVisibility(View.VISIBLE);
                            passwordEntered.setVisibility(View.VISIBLE);
                            ConfirmPasswordText.setVisibility(View.VISIBLE);
                            confirmEntered.setVisibility(View.VISIBLE);
                            setNewPasswordBtn.setVisibility(View.VISIBLE);
                            securityQuestionText.setVisibility(View.VISIBLE);
                            questionFromData.setVisibility(View.VISIBLE);
                            answerText.setVisibility(View.VISIBLE);
                            answerEntered.setVisibility(View.VISIBLE);
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Log.d("GET Data onResponse Catch Block", e.toString());
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("GET Data onError", error.toString());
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

    /* This PUT request changes the given user's password to what they entered */
    private void makePUTJsonObjReq() {
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.PUT,
                PUT + id,
                PUTobject,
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
                        Log.d("PUT onError", error.toString());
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
