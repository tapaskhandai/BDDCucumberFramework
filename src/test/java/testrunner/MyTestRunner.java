package testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.DataProvider;

import java.awt.*;
import java.io.File;

@CucumberOptions(features = "src/test/resources/features", glue = { "stepdefinitions",
		"appHooks" }, dryRun = false, monochrome = true, plugin = { "pretty",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:", "timeline:test-output-thread/",
				"rerun:target/failedrerun.txt" }, tags = "@datatable")

public class MyTestRunner extends AbstractTestNGCucumberTests {
	
	@Override
	@DataProvider(parallel = true)
	public Object[][] scenarios() {
		return super.scenarios();
	}

	@AfterSuite
	public void openExtentSparkReport() {
		try {
			Thread.sleep(2000); // Wait for report to be generated
			String pathOfExtentReport = System.getProperty("user.dir") + "/test-output/SparkReport/spark.html";
			File extentreport = new File(pathOfExtentReport);
			if (extentreport.exists()) {
				Desktop.getDesktop().browse(extentreport.toURI());
			}
		} catch (Exception e) {
			System.err.println("Failed to open Extent Spark report: " + e.getMessage());
		}
	}
}