package com.example.androidexample;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withEffectiveVisibility;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.filters.LargeTest;
import androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;


@RunWith(AndroidJUnit4ClassRunner.class)
@LargeTest

public class GracieLoginTest {
    private static final int SIMULATED_DELAY_MS = 1000;

    @Rule
    public ActivityScenarioRule<Login> LoginActivityScenarioRule = new ActivityScenarioRule<>(Login.class);

    //this tests that the login functionality works as expected
    @Test
    public void loginTest(){
        String testUsername = "link11";
        String testPassword = "link11";

        LoginActivityScenarioRule.getScenario().onActivity(activity -> {
            activity.usernameEditText.setText(testUsername);
            activity.passwordEditText.setText(testPassword);
        });

        onView(withId(R.id.login_login_btn)).perform(click());
        try {
            Thread.sleep(SIMULATED_DELAY_MS);
        } catch (InterruptedException e) {}

        //check that Home screen Play button is visible, meaning login worked
        onView(withId(R.id.HomePlayBtn)).check(matches(withEffectiveVisibility(ViewMatchers.Visibility.VISIBLE)));
    }
}