package com.example.androidexample;

import com.example.androidexample.CharacterCustomization;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import androidx.core.content.ContextCompat;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.filters.LargeTest;
import androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner;

import static androidx.core.app.NotificationCompat.getColor;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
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
import static com.example.androidexample.Settings.testingMasterVolume;
import static com.example.androidexample.User.username;
import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.instanceOf;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import android.content.Context;


public class LincolnSettingsTest {

    private static final int SIMULATED_DELAY_MS = 1000;

    private static int blue = R.color.blue;


    //@Rule
    //public ActivityScenarioRule<Leaderboard> leaderboardActivityScenario = new ActivityScenarioRule<>(Leaderboard.class);

    /**
     * Start the server and run this test
     *
     * This test uses the default string value specified within the activity
     * instead of the input string from edittext
     *
     * the default string value is set by activityScenarioRule upon activity creation
     * meanwhile the switch is set to reading the default value
     */
    //@Test
    /*public void reverseDefaultString(){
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
    }*/


   @Rule
    public ActivityScenarioRule<Settings> settingsActivityScenario = new ActivityScenarioRule<>(Settings.class);
    @Test
    public void editSettingsText() {

        onView(withId(R.id.editMasterVolume)).perform(click());
        onView(withId(R.id.editMasterVolume)).perform(replaceText("50"));
        onView(withId(R.id.editMasterVolume)).perform(closeSoftKeyboard());

        onView(withId(R.id.editMusicVolume)).perform(click());
        onView(withId(R.id.editMusicVolume)).perform(replaceText("63"));
        onView(withId(R.id.editMasterVolume)).perform(closeSoftKeyboard());

        onView(withId(R.id.editEffectsVolume)).perform(click());
        onView(withId(R.id.editEffectsVolume)).perform(replaceText("74"));
        onView(withId(R.id.editMasterVolume)).perform(closeSoftKeyboard());

        onView(withId(R.id.editMasterVolume)).check(matches(withText("50")));
        onView(withId(R.id.editMusicVolume)).check(matches(withText("63")));
        onView(withId(R.id.editEffectsVolume)).check(matches(withText("74")));

        onView(withId(R.id.ApplyBtn)).perform(click());
        // Put thread to sleep to allow volley to handle the request
        try {
            Thread.sleep(SIMULATED_DELAY_MS);
        } catch (InterruptedException e) {}

        //Testing to make sure the PUT request works for putting edited volume into the database.
        assertEquals(testingMasterVolume, 50,0.01);
    }



    @Test
    public void userLogsOut() {

        settingsActivityScenario.getScenario().onActivity(activity -> {
            activity.testUser.setUsername("link");
        });

        //Ensuring that the username is link before we change it to null
        assertEquals(username, "link");


        onView(withId(R.id.LogoutBtn)).perform(click());
        // Put thread to sleep to allow volley to handle the request
        try {
            Thread.sleep(SIMULATED_DELAY_MS);
        } catch (InterruptedException e) {}

        //Checking to make sure that we set username to null when the user is logged out.
        assertNull(username);
    }




}
