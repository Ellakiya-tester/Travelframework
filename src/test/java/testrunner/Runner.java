package testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = "src/test/resources/Features",
	    glue = {"tasks"},
	    plugin = {"pretty", "html:target/cucumber-report.html"}
	)
public class Runner extends AbstractTestNGCucumberTests {
}