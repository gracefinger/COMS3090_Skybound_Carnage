package com.example.androidexample;

import com.example.androidexample.CharacterCustomization;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import androidx.core.content.ContextCompat;
import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.filters.LargeTest;
import androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner;

import static androidx.core.app.NotificationCompat.getColor;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withEffectiveVisibility;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withSpinnerText;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.core.StringEndsWith.endsWith;
import static androidx.test.espresso.Espresso.onData;
import static com.example.androidexample.CharacterCustomization.userColorGlobal;
import static com.example.androidexample.Leaderboard.globalGetInitiated;
import static com.example.androidexample.Leaderboard.isLeaderboardTest;
import static com.example.androidexample.Leaderboard.lifetimeGetInitiated;
import static com.example.androidexample.Leaderboard.localGetInitiated;
import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.instanceOf;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;


public class LincolnLeaderboardTest {

    private static final int SIMULATED_DELAY_MS = 2000;


    @Rule
    public ActivityScenarioRule<Leaderboard> LeaderboardActivityScenario = new ActivityScenarioRule<>(Leaderboard.class);



    @Test
    public void LeaderboardGetRequestTest() {

        isLeaderboardTest = true;



        //Making sure the get requests for lifetime, global, and local haven't started yet.
        assertFalse(lifetimeGetInitiated);
        assertFalse(localGetInitiated);
        assertFalse(globalGetInitiated);

        // Put thread to sleep to allow volley to handle the request
        //Click lifetime button to get the user stats
        onView(withId(R.id.lifetimeBtn)).perform(click());
        try {
            Thread.sleep(SIMULATED_DELAY_MS);
        } catch (InterruptedException e) {}

        //Makes sure that the get request for lifetime was completed.
        assertTrue(lifetimeGetInitiated);

       // Put thread to sleep to allow volley to handle the request
        //Click global button to get the user stats
        onView(withId(R.id.globalBtn)).perform(click());
        try {
            Thread.sleep(SIMULATED_DELAY_MS);
        } catch (InterruptedException e) {}

        //Makes sure that the get request for global was completed.
        assertTrue(globalGetInitiated);

        // Put thread to sleep to allow volley to handle the request
        //Click local button to get the user stats
        onView(withId(R.id.localBtn)).perform(click());
        try {
            Thread.sleep(SIMULATED_DELAY_MS);
        } catch (InterruptedException e) {}

        //Makes sure that the get request for local was completed.
        assertTrue(localGetInitiated);

        isLeaderboardTest = false;

    }
}
