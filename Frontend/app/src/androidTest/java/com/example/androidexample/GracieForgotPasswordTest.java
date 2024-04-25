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
public class GracieForgotPasswordTest {
    private static final int SIMULATED_DELAY_MS = 1000;

    @Rule
    public ActivityScenarioRule<ForgotPassword> ForgotPasswordActivityScenarioRule = new ActivityScenarioRule<>(ForgotPassword.class);

    //this tests that the create new password button verifies that the given email is valid
    @Test
    public void verifyEmail(){
        //set test values
        String testEmail = "linkypoo@gmail.com";

        //set scenario activity constants
        ForgotPasswordActivityScenarioRule.getScenario().onActivity(activity -> {
            activity.emailEntered.setText(testEmail);
        });

        //put thread to sleep on create password button click
        onView(withId(R.id.create_new_password_btn)).perform(click());
        try {
            Thread.sleep(SIMULATED_DELAY_MS);
        } catch (InterruptedException e) {}

        //check that set as new password button is displayed
        onView(withId(R.id.set_new_password_btn)).check(matches(withEffectiveVisibility(ViewMatchers.Visibility.VISIBLE)));
    }
}
