package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/resources/features",
		glue = { "stepDefinitions" },
		plugin = { "pretty","html:target/cucumber-reports/cucumber-html-report.html","json:target/cucumber-json-report.json" },
		monochrome = true,
		tags = "not @Sanity and not @Regression"
		)
/*
 tags = "@Regression" --> Executes all scenarios tagged with @Regression
 tags = "@Regression and @Sanity" --> Executes scenarios tagged with both @Regression and @Sanity
 tags = "@Regression or @Sanity" --> Executes scenarios tagged with either @Regression or @Sanity
 tags = "not @Regression" --> Executes all scenarios except those tagged with @Regression
 dryRun = true --> Checks if all steps have step definitions without executing the tests
 */
public class testRunner extends AbstractTestNGCucumberTests {
}
