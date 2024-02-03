package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
public class PunchingBagActivity extends AppCompatActivity {
    private TextView punchText; //define main message at the top
    private Button punchBtn; //define punch button variable
    private Button apologyBtn; //define apology button variable
    private Button backBtn; //define back button variable

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_punch_bag);

        /* initialize UI elements */
        punchText = findViewById(R.id.punch_bag_msg_txt);
        punchBtn = findViewById(R.id.punch_bag_punch_btn);
        apologyBtn = findViewById(R.id.punch_bag_apology_btn);
        backBtn = findViewById(R.id.punch_bag_back_btn);

        /* when punch btn is pressed, message becomes a sad face*/
        punchBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { punchText.setText("Ouch! That hurt! :(");
            }
        });

        /* when apology btn is pressed, message forgives user */
        apologyBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { punchText.setText("That's okay. I forgive you. :)");
            }
        });

        /* when back btn is pressed, switch back to MainActivity */
        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PunchingBagActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
}
