package com.example.androidexample;

import com.example.androidexample.CharacterCustomization;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.filters.LargeTest;
import androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.core.StringEndsWith.endsWith;


public class LincolnSystemTest {
    @Rule
    public ActivityScenarioRule<CharacterCustomization> activityScenarioRule = new ActivityScenarioRule<>(CharacterCustomization.class);

    /**
     * Start the server and run this test
     *
     * This test uses the default string value specified within the activity
     * instead of the input string from edittext
     *
     * the default string value is set by activityScenarioRule upon activity creation
     * meanwhile the switch is set to reading the default value
     */
    @Test
    public void reverseDefaultString(){
        String testString = "defaultstring";
        String resultString = "gnirtstluafed";

        activityScenarioRule.getScenario().onActivity(activity -> {
            activity.defaultString = testString;
            activity.aSwitch.setChecked(true);
        });

        onView(withId(R.id.submit)).perform(click());
        // Put thread to sleep to allow volley to handle the request
        try {
            Thread.sleep(SIMULATED_DELAY_MS);
        } catch (InterruptedException e) {}

        // Verify that volley returned the correct value
        onView(withId(R.id.myTextView)).check(matches(withText(endsWith(resultString))));
    }


}
