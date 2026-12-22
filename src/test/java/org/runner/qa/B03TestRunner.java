package org.runner.qa;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "classpath:RegistrationandCheckoutFunctionality.feature",
		glue = {"org.Stepdefinitions.qa", "org.Hooks.qa"},
		plugin = {"pretty", "html:target/B03TC-report.html"}
			)

public class B03TestRunner extends AbstractTestNGCucumberTests {

}
