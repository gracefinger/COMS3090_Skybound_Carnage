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
import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.instanceOf;
import static org.junit.Assert.assertEquals;

import android.content.Context;


public class LincolnCharCustomizationTest {

    private static final int SIMULATED_DELAY_MS = 1000;
    
    private static int blue = R.color.blue;

    @Rule
    public ActivityScenarioRule<CharacterCustomization> characterCustomizationActivityScenario = new ActivityScenarioRule<>(CharacterCustomization.class);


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

    @Test
    public void pressBlueText() {
        /* characterCustomizationActivityScenario.getScenario().onActivity(activity -> {
            onView(withId(R.id.spColor)).perform(click());
            onData(allOf(is(instanceOf(String.class)), is("blue"))).perform(click());
            //onView(withText("blue")).perform(click());
            onView(withId(R.id.spColor)).check(matches(withSpinnerText(containsString("blue"))));

        });*/
        onView(withId(R.id.spColor)).perform(click());
        //onData(allOf(is(instanceOf(String.class)), is("blue"))).perform(click());
        onView(withText("blue")).perform(click());
        onView(withId(R.id.spColor)).check(matches(withSpinnerText(containsString("blue"))));

        onView(withId(R.id.spClass)).perform(click());
        //onData(allOf(is(instanceOf(String.class)), is("blue"))).perform(click());
        onView(withText("magic")).perform(click());
        onView(withId(R.id.spClass)).check(matches(withSpinnerText(containsString("magic"))));

        // Put thread to sleep to allow volley to handle the request
        onView(withId(R.id.doneButton)).perform(click());
        try {
            Thread.sleep(SIMULATED_DELAY_MS);
        } catch (InterruptedException e) {}


        assertEquals(userColorGlobal, blue);

    }


   /* @Rule
    public ActivityScenarioRule<Settings> settingsActivityScenario = new ActivityScenarioRule<>(Settings.class);
    @Test
    public void editSettingsText() {

        onView(withId(R.id.editMasterVolume)).perform(click(),typeText("50"));
        onView(withId(R.id.editMasterVolume)).check(matches(withText("50")));

        onView(withId(R.id.editMusicVolume)).perform(click(), typeText("63"));
        onView(withId(R.id.editMusicVolume)).check(matches(withText("63")));

        onView(withId(R.id.editEffectsVolume)).perform(click(), typeText("74"));
        onView(withId(R.id.editEffectsVolume)).check(matches(withText("74")));


       onView(withId(R.id.editMasterVolume)).perform(typeText("50"));
        onView(withId(R.id.editMusicVolume)).perform(typeText("63"));
        onView(withId(R.id.editEffectsVolume)).perform(typeText("74"));
    }*/




}
