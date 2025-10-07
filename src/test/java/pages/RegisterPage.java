package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import utilities.SeleniumUtilities;

public class RegisterPage extends SeleniumUtilities{

	private WebDriver driver;

	public RegisterPage(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//h1")
	List<WebElement> label_automationDemoSite;
	

	public void verifyAutomationDemoSiteIsDisplayed() {
		Assert.assertTrue(label_automationDemoSite.size() > 0);
	}

}
