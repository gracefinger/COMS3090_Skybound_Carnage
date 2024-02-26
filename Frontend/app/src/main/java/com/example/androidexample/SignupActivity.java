package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class SignupActivity extends AppCompatActivity {

    private TextView TopMessage;   //this is the message at the top
    private EditText usernameEditText;  // define username edittext variable
    private EditText passwordEditText;  // define password edittext variable
    private EditText confirmEditText;   // define confirm edittext variable
    private Button loginButton;         // define login button variable
    private Button signupButton;        // define signup button variable
    private Button backButton;          //define back button variable - takes back to Home
    private boolean hasSignedUp = false; //define a boolean to determine if user has signed up yet
    private String username; //username variable
    private String password; //password variable
    private String confirm; //confirm variable

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        /* initialize UI elements */
        usernameEditText = findViewById(R.id.signup_username_edt);  // link to username edtext in the Signup activity XML
        passwordEditText = findViewById(R.id.signup_password_edt);  // link to password edtext in the Signup activity XML
        confirmEditText = findViewById(R.id.signup_confirm_edt);    // link to confirm edtext in the Signup activity XML
        loginButton = findViewById(R.id.signup_login_btn);    // link to login button in the Signup activity XML
        signupButton = findViewById(R.id.signup_signup_btn);  // link to signup button in the Signup activity XML
        backButton = findViewById(R.id.signup_back_btn);      //link to back button in the Signup activity XML
        TopMessage = findViewById(R.id.signup_top_message); //link to top message in the XML

        /* click listener on login button pressed */
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(hasSignedUp) {
                    /* when login button is pressed, use intent to switch to Login Activity */
                    Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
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
                password = passwordEditText.getText().toString();
                confirm = confirmEditText.getText().toString();

                if (password.equals(confirm)){
                    Toast.makeText(getApplicationContext(), "Signing up", Toast.LENGTH_LONG).show();
                    hasSignedUp = true;
                }
                else {
                    Toast.makeText(getApplicationContext(), "Password does not match", Toast.LENGTH_LONG).show();
                }
            }
        });

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /* when back button is pressed, use intent to switch back to Home*/
                Intent intent = new Intent(SignupActivity.this, HomeScreen.class);
                startActivity(intent);  // go to LoginActivity
            }
        });
    }
}