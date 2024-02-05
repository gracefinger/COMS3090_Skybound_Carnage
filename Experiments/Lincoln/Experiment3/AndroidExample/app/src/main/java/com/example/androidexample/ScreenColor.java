package com.example.androidexample;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;


public class ScreenColor extends AppCompatActivity {

    ImageView imgView; //instance variable that allows me to interact with the imageview widget in the xml file
    TextView mColorValues; //Used to set the "HEX: " and "RGB: " text in the color wheel activity screen
    View mColorViews; // Used to show the color you have chosen in the rectangle that pops up

    public String globalBackgroundColor; //Used to store global background information, don't think it does anything but not deleting in case
    private Button backToMainButton; //Sends user back to main screen

    Bitmap bitmap; //Data structure that holds the image information like pixels, width, and height

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_screencolor);             // link to Main activity XML

        backToMainButton = findViewById(R.id.back_to_main_button);  //link for button to go back to main screen in xml file


        imgView = findViewById(R.id.colorPickers);  // link to image in the ScreenColor activity XML
        mColorValues = findViewById(R.id.displayValues); // link to RGB values in the ScreenColor activity XML
        mColorViews = findViewById(R.id.displayColors); /// link to image in the ScreenColor activity XML


        imgView.setDrawingCacheEnabled(true); //Allows the imgView instance to store content in bitmap
        imgView.buildDrawingCache(true); //Builds the drawing cache for the imgView instance. Drawing cache allows View to store drawn content in bitmap

        //Line below allows the user to click the color wheel to change the color on the screen
        imgView.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent event) {
                //Below line checks if user is pressing down on wheel, or dragging mouse around wheel
                if (event.getAction() == MotionEvent.ACTION_DOWN || event.getAction() == MotionEvent.ACTION_MOVE) {
                    bitmap = imgView.getDrawingCache(); //Gets the information of the color that the user is pressing down
                    int pixels = bitmap.getPixel((int) event.getX(), (int) event.getY()); //Getting the exact color of the pixel it is pressing down on

                    int r = Color.red(pixels); //Used to output the R value of RGB to the screen
                    int g = Color.green(pixels); //Used to output the G value of RGB to the screen
                    int b = Color.blue(pixels); //Used to output the B value of RGB to the screen

                    String hex = "#" + Integer.toHexString(pixels); //Use to output the hex value of the RGB to screen
                    globalBackgroundColor = hex; //Used for global background color
                    mColorViews.setBackgroundColor(Color.rgb(r, g, b)); //Used for setting the color in the rectangle that shows up on the screen when you press down on the color wheel.
                    mColorValues.setText(("RGB: " + r + ", " + g + ", b " + " \nHEX:" + hex)); //Displays the RGB values in RGB form and hex form.
                }
                return true;
            }
        });


        /* click listener on back button pressed */
        backToMainButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                /* when back button is pressed, use intent to switch to main Activity which is home screen */
                Intent intent = new Intent(ScreenColor.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
    }
