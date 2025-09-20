package runners;

import org.junit.runner.Description;
import org.junit.runner.notification.RunListener;

public class CustomTestListener extends RunListener {
    @Override
    public void testStarted(Description description) throws Exception {
        System.out.println("Test Started: " + description.getDisplayName());
    }

    @Override
    public void testFinished(Description description) throws Exception {
        System.out.println("Test Finished: " + description.getDisplayName());
    }

    @Override
    public void testFailure(org.junit.runner.notification.Failure failure) throws Exception {
        System.out.println("Test Failed: " + failure.getDescription().getDisplayName());
    }
}
