package org.runner.qa;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "classpath:CartFunctionality.feature",
		glue = {"org.Stepdefinitions.qa", "org.Hooks.qa"},
		tags = "@smoke",
		plugin = {"pretty", "html:target/B01TC-report.html"}
			)

public class B01TestRunner extends AbstractTestNGCucumberTests {

}
