package stepdefinitions;

import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.LoginPage;

public class LoginPageSteps {

	private LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

	@Given("I click on skip-sign-in button on url")
	public void i_click_on_skip_sign_in_button_on_url() {
		loginPage.clickOnSkipSignInButton();
	}

	@Then("I validate page title as {string}")
	public void i_validate_page_title_as(String expectedTitle) {

		loginPage.verifyLoginPageTitle(expectedTitle);
	}
	
	@Then("I validate email id for sign up textbox is displayed")
	public void i_validate_email_id_for_sign_up_textbox_is_displayed() {
		loginPage.verifyEmailtextboxIsDisplayed();
	}
}
