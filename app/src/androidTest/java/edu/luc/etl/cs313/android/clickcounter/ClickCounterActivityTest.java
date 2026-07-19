package edu.luc.etl.cs313.android.clickcounter;

import androidx.test.filters.SmallTest;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import org.junit.Before;
import org.junit.Rule;
import org.junit.runner.RunWith;

/**
 * Concrete Android test subclass. Has to inherit from framework class and uses delegation to
 * concrete subclass of abstract test superclass.
 *
 * @author laufer
 * @see https://developer.android.com/tools/testing/activity_testing.html
 */
@RunWith(AndroidJUnit4.class)
@SmallTest
public class ClickCounterActivityTest extends AbstractClickCounterActivityTest {

  @Rule
  public ActivityScenarioRule<ClickCounterActivity> activityRule =
          new ActivityScenarioRule<>(ClickCounterActivity.class);

  private ClickCounterActivity activity;

  @Before
  public void captureActivity() {
    activityRule.getScenario().onActivity(a -> activity = a);
  }

  @Override
  protected ClickCounterActivity getActivity() {
    return activity;
  }
}