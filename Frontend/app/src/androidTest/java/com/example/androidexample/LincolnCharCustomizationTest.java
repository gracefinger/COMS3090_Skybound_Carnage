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


    @Test
    public void pressBlueText() {

        //Following two blocks just make sure that text clicked by user matches up with text in spinner object.
        onView(withId(R.id.spColor)).perform(click());
        onView(withText("blue")).perform(click());
        onView(withId(R.id.spColor)).check(matches(withSpinnerText(containsString("blue"))));

        onView(withId(R.id.spClass)).perform(click());
        onView(withText("magic")).perform(click());
        onView(withId(R.id.spClass)).check(matches(withSpinnerText(containsString("magic"))));

        // Put thread to sleep to allow volley to handle the request
        onView(withId(R.id.doneButton)).perform(click());
        try {
            Thread.sleep(SIMULATED_DELAY_MS);
        } catch (InterruptedException e) {}


        //Testing to make sure the POST request worked for setting global user color to blue
        //Our userColorGlobal variable proves that the blue was correctly assigned.
        assertEquals(userColorGlobal, blue);

    }


}
