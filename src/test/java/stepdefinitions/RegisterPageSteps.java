package stepdefinitions;

import factory.DriverFactory;
import io.cucumber.java.en.Then;
import pages.RegisterPage;

public class RegisterPageSteps {
	
	private RegisterPage registerPage=new RegisterPage(DriverFactory.getDriver());
	
	@Then("I validate automation demo site is displayed")
	public void i_validate_automation_demo_site_is_displayed() {
		registerPage.verifyAutomationDemoSiteIsDisplayed();
	}
}
