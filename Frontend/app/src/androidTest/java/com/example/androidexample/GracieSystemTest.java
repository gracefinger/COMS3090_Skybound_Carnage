package com.example.androidexample;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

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
    public ActivityScenarioRule<Signup> SignupActivityScenarioRule = new ActivityScenarioRule<>(Signup.class);
    public ActivityScenarioRule<Login> LoginActivityScenarioRule = new ActivityScenarioRule<>(Login.class);

    //this tests that the verify username functionality works as expected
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

        onView(withId(R.id.verifiedText)).check(matches(withText("verified!")));
    }

    //this tests that the login functionality works as expected
    @Test
    public void loginTest(){
        String testUsername = "stinky_sofi";
        String testPassword = "daddy";

        LoginActivityScenarioRule.getScenario().onActivity(activity -> {
            activity.usernameEditText.setText(testUsername);
            activity.passwordEditText.setText(testPassword);
        });

        onView(withId(R.id.login_login_btn)).perform(click());
        try {
            Thread.sleep(SIMULATED_DELAY_MS);
        } catch (InterruptedException e) {}

        onView(withId(R.id.successfulText)).check(matches(withText("successful!")));
    }
}
