package com.example.androidexample;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Html;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    //Created three textview variables for the three lines of text
    private TextView messageText;   // define message textview variable
    private TextView messageText2;
    private TextView messageText3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // link to Main activity XML

        //Finding the view for each of the textview blocks in the
        //XML file and assigning them to the variables.
        messageText = findViewById(R.id.main_msg_txt);
        messageText2 = findViewById(R.id.main_msg_txt2);
        messageText3 = findViewById(R.id.main_msg_txt3);

        //Used the font color attribute to change the color to red for the word popping in the first sentence.
        String fullText = "What is <font color='#FF0000'>popping</font> world!";
        String fullText2 = "Hope you're good!";
        String fullText3 = "Thanks for stopping by!";

        /* initialize UI elements */
        //Has to use Html.fromHtml for it to work with the font color attribute.
        messageText.setText(Html.fromHtml(fullText));
        messageText2.setText(fullText2);

        //Spannable string object allows you to add specific formats to parts of
        //the text. Wanted to try out different version than the previously stated Html
        //version.
        SpannableString spannableString = new SpannableString(fullText3);

        //Assigning each word a color based on the starting and ending index of the
        //character in the string.
        spannableString.setSpan(new ForegroundColorSpan(Color.RED), 0, 6, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        spannableString.setSpan(new ForegroundColorSpan(Color.BLUE), 7, 10, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        spannableString.setSpan(new ForegroundColorSpan(Color.GREEN), 11, 19, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        spannableString.setSpan(new ForegroundColorSpan(Color.rgb(200,200,100)), 20, 23, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        messageText3.setText(spannableString);
    }
}