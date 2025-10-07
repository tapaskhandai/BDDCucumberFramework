package appHooks;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "@target/failedrerun.txt", glue = { "stepdefinitions",
		"appHooks" }, dryRun = false, monochrome = true, plugin = { "pretty",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:", "timeline:test-output-thread/",
				"rerun:target/failedrerun.txt" })
public class FailedRunTests extends AbstractTestNGCucumberTests{

}
