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
public class GracieSignupTest {
    private static final int SIMULATED_DELAY_MS = 1000;

    @Rule
    public ActivityScenarioRule<Signup> SignupActivityScenarioRule = new ActivityScenarioRule<>(Signup.class);

    //this tests that the verify username functionality works as expected
    @Test
    public void verifyUsername(){
        String testUsername = "cccccccccccc";

        SignupActivityScenarioRule.getScenario().onActivity(activity -> {
            activity.usernameEditText.setText(testUsername);
        });

        onView(withId(R.id.verifyBtn)).perform(click());
        try {
            Thread.sleep(SIMULATED_DELAY_MS);
        } catch (InterruptedException e) {}

        onView(withId(R.id.verifiedText)).check(matches(withEffectiveVisibility(ViewMatchers.Visibility.VISIBLE)));
    }

    //this tests to see if the signup functionality works as expected
    @Test
    public void createAccount(){
        //set test values
        String testUsername = "cccccccccc";
        String testEmail = "cccccccccc@gmail.com";
        String testPassword = "password";
        int testQuestion = 1; //What is your mother's maiden name?
        String testAnswer = "LastName";

        //set scenario activity constants
        SignupActivityScenarioRule.getScenario().onActivity(activity -> {
            activity.isUniqueUsername = true;
            activity.usernameEditText.setText(testUsername);
            activity.emailEditText.setText(testEmail);
            activity.passwordEditText.setText(testPassword);
            activity.confirmEditText.setText(testPassword);
            activity.question = testQuestion;
            activity.securityQAnswer.setText(testAnswer);
        });

        //put thread to sleep
        onView(withId(R.id.signup_signup_btn)).perform(click());
        try {
            Thread.sleep(SIMULATED_DELAY_MS);
        } catch (InterruptedException e) {}

        //check that login button is displayed
        onView(withId(R.id.signup_login_btn)).check(matches(withEffectiveVisibility(ViewMatchers.Visibility.VISIBLE)));
    }
}
