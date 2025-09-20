package runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"stepdefinitions"},
	plugin = {
	        "pretty",
	        "json:target/cucumber.json",  // JSON for reporting
	        "html:target/cucumber-html-report", // Direct HTML report
	        "junit:target/cucumber.xml"   // Optional JUnit report
	},
//{"pretty", "html:target/cucumber-reports"},
monochrome = true
)
public class TestRunner {
}