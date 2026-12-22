package org.runner.qa;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "classpath:GuestCheckoutFunctionality.feature",
		glue = {"org.Stepdefinitions.qa", "org.Hooks.qa"},
		plugin = {"pretty", "html:target/B04TC-report.html"}
			)

public class B04TestRunner extends AbstractTestNGCucumberTests {

}
