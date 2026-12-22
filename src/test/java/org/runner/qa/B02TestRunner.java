package org.runner.qa;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "classpath:RemoveFromCartFunctionality.feature",
		glue = {"org.Stepdefinitions.qa", "org.Hooks.qa"},
		plugin = {"pretty", "html:target/B02TC-report.html"}
			)

public class B02TestRunner extends AbstractTestNGCucumberTests {

}
