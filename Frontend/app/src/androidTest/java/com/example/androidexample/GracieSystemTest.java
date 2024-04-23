package com.example.androidexample;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.filters.LargeTest;
import androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4ClassRunner.class)
@LargeTest
public class GracieSystemTest {
    private static final int SIMULATED_DELAY_MS = 500;

    @Rule
    public ActivityScenarioRule<Login> LoginActivityScenarioRule = new ActivityScenarioRule<>(Login.class);

    @Rule
    public ActivityScenarioRule<Signup> SignupActivityScenarioRule = new ActivityScenarioRule<>(Signup.class);

    //signup test - successful creation of account
    @Test
    public void verifyUsername(){
        String testUsername = "randomUser";

        SignupActivityScenarioRule.getScenario().onActivity(activity -> {
            activity.username = testUsername;
        });

        onView(withId(R.id.verifyBtn)).perform(click());
        try {
            Thread.sleep(SIMULATED_DELAY_MS);
        } catch (InterruptedException e) {}

        onView()
    }

//        onView(withId(R.id.submit)).perform(click());
//        // Put thread to sleep to allow volley to handle the request
//        try {
//            Thread.sleep(SIMULATED_DELAY_MS);
//        } catch (InterruptedException e) {}
//
//        // Verify that volley returned the correct value
//        onView(withId(R.id.myTextView)).check(matches(withText(endsWith(resultString))));

}
