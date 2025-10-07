package appHooks;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utilities.ConfigReader;

public class ApplicationHooks {

	private DriverFactory driverFactory;
	private WebDriver driver;
	private ConfigReader configReader;
	public Properties prop;
	public static Logger log = LogManager.getLogger(ApplicationHooks.class);

	@Before(order = 0) // execute first
	public void getProperty() {
		configReader = new ConfigReader();
		prop = configReader.setProperties();
	}

	@Before(order = 1) // execute second
	public void launchBrowser() {
		driverFactory = new DriverFactory();
		driver = driverFactory.init_driver(prop);
		log.info("Browser launched successfully");
		driver.get(prop.getProperty("url"));
		log.info("Url launched successfully");
	}

	@After(order = 0) // execute second
	public void tearDown() throws InterruptedException {
		if (driver != null) {
			driver.quit();
			log.info("driver closed successfully");
		}
	}

	@After(order = 1) // execute first
	public void captureScreenshotOnFailure(Scenario scenario) throws IOException {
		if (scenario.isFailed() && driver != null) {
			byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
			scenario.attach(screenshot, "image/png", scenario.getName());

			// 2. Save screenshot to file (for Extent Adapter)
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
			String screenshotName = scenario.getName().replaceAll(" ", "_") + "_" + timestamp;
			String screenshotPath = System.getProperty("user.dir") + "/test-output/Screenshots/" + screenshotName
					+ ".png";
			FileUtils.copyFile(src, new File(screenshotPath));

			log.info("Screenshot taken and attached to the Report");
		}

	}

}