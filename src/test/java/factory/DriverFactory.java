package factory;

import java.util.Arrays;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class DriverFactory {

	public WebDriver driver;

	public static ThreadLocal<WebDriver> thlocalDriver = new ThreadLocal<WebDriver>();

	/**
	 * This method is used to initialize the thread local driver on the basis of
	 * given browser
	 * 
	 * @param browser
	 * @return
	 */

	public WebDriver init_driver(Properties prop) {

		String browser = prop.getProperty("browser");

		if (browser.equalsIgnoreCase("chrome")) {

			ChromeOptions chromeOpt = new ChromeOptions();
			chromeOpt.setExperimentalOption("excludeSwitches", Arrays.asList("enable-automation"));

			if ("true".equalsIgnoreCase(prop.getProperty("headless"))) {
				chromeOpt.addArguments("--headless");
			}
			if (prop.getProperty("incognito").equalsIgnoreCase("true")) {
				chromeOpt.addArguments("--incognito");
			}

			thlocalDriver.set(new ChromeDriver(chromeOpt));

		} else if (browser.equalsIgnoreCase("edge")) {
			EdgeOptions edgeOptions = new EdgeOptions();

			// Remove "Edge is being controlled by automated test software" message
			edgeOptions.setExperimentalOption("excludeSwitches", Arrays.asList("enable-automation"));

			// Headless mode
			if ("true".equalsIgnoreCase(prop.getProperty("headless"))) {
				edgeOptions.addArguments("--headless=new"); // Use --headless=new for modern Edge
			}

			// InPrivate (incognito) mode
			if ("true".equalsIgnoreCase(prop.getProperty("incognito"))) {
				edgeOptions.addArguments("--inprivate");
			}

			thlocalDriver.set(new EdgeDriver(edgeOptions));

		} else {
			thlocalDriver.set(new ChromeDriver());
		}
		getDriver().manage().deleteAllCookies();
		getDriver().manage().window().maximize();

		return getDriver();
	}

	/**
	 * this is used to get the driver with ThreadLocal
	 * 
	 * @return
	 */
	public static synchronized WebDriver getDriver() {
		return thlocalDriver.get();
	}

}
