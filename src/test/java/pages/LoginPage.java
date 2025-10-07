package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import utilities.SeleniumUtilities;

public class LoginPage extends SeleniumUtilities {

	private WebDriver driver;

	// 1. constructor of page class:
	public LoginPage(WebDriver rdriver) {
		driver = rdriver;
		PageFactory.initElements(driver, this);
	}

	// 2.Locators
	@FindBy(xpath = "//button[@id='btn2']")
	WebElement button_skip_sign_in;

	@FindBy(xpath = "//input[@data-qa='login-email']")
	WebElement textbox_username;

	@FindBy(xpath = "//input[@placeholder='Password']")
	WebElement textbox_password;

	@FindBy(xpath = "//input[@id='email']")
	List<WebElement> textbx_email;

	@FindBy(css = "button[data-qa='login-button']")
	WebElement button_login;

	// 3. page actions

	public void clickOnSkipSignInButton() {
		button_skip_sign_in.click();
	}

	public void verifyLoginPageTitle(String expectedtitle) {
		Assert.assertEquals(getTitle(), expectedtitle);
	}

	public void verifyEmailtextboxIsDisplayed() {
		Assert.assertTrue(textbx_email.size() > 0);
	}
}
