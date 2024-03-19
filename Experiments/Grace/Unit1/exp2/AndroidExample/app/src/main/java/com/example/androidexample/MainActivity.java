package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {

    //In this experiment, I kept the counting activity as is, but I added another
    //activity in which you are prompted to "punch" someone. There is a button
    //to punch them, in which the app responds by saying "Ouch, that hurt."
    //The next button I added is to apologize, in which the app responds
    //by forgiving you. Finally, you can return to the main screen with
    //the third button.

    private TextView messageText;     // define message textview variable
    private Button counterButton;     // define counter button variable
    private Button punchButton;       // I added this punch button variable

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);             // link to Main activity XML

        /* initialize UI elements */
        messageText = findViewById(R.id.main_msg_txt);      // link to message textview in the Main activity XML
        counterButton = findViewById(R.id.main_counter_btn);// link to counter button in the Main activity XML
        punchButton = findViewById(R.id.main_punching_btn); // link to punch button in the Main activity XML

        /* extract data passed into this activity from another activity */
        Bundle extras = getIntent().getExtras();
        if(extras == null) {
            messageText.setText("Intent Example");
        } else {
            String number = extras.getString("NUM");  // this will come from LoginActivity
            messageText.setText("Your number was " + number);
        }

        /* click listener on counter button pressed */
        counterButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                /* when counter button is pressed, use intent to switch to Counter Activity */
                Intent intent = new Intent(MainActivity.this, CounterActivity.class);
                startActivity(intent);
            }
        });

        /* click listener on punch button pressed */
        punchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                /* when punch button is pressed, use intent to switch to Punch Activity */
                Intent intent = new Intent(MainActivity.this, PunchingBagActivity.class);
                startActivity(intent);
            }
        });
    }
}