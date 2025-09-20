package runners;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runner.JUnitCore;

@RunWith(Suite.class)
@Suite.SuiteClasses({ TestRunner.class })
public class SuiteRunner {
    static {
        JUnitCore core = new JUnitCore();
        core.addListener(new CustomTestListener());
    }
}