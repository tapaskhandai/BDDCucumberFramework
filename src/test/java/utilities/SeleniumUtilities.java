package utilities;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import appHooks.ApplicationHooks;
import factory.DriverFactory;

public class SeleniumUtilities extends DriverFactory {

	public void mouseHoverOnProfileIcon(WebElement ele) {

		try {
			Actions action = new Actions(getDriver());
			action.moveToElement(ele).perform();
		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public void scrollToElement(WebElement ele) {

		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView()", ele);
		} catch (Exception e) {

			e.printStackTrace();
		}

	}

	public void selectFromDropDownByvisibleText(WebElement ele, String text) {

		try {
			Select select = new Select(ele);
			select.selectByVisibleText(text);
		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public void enterText(WebElement ele, String text) {

		try {
			ele.sendKeys(text);
			ApplicationHooks.log.info(text + "entered successfully");
		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public void explicitWait(WebElement ele, long timeoutinsec) {
		try {
			WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(timeoutinsec));
//			String str = ele.toString();
//			System.out.println(str);
//			String[] data = str.split(":");
//			String data2 = data[2].trim();
//			String data3 = data2.substring(0, data2.length() - 1);
//			System.out.println(data3);
//			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(data3)));
			wait.until(ExpectedConditions.visibilityOf(ele));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void switchToWindowByTitle(String title) {
		try {
			Set<String> allWindows = driver.getWindowHandles();
			for (String childWindow : allWindows) {
				driver.switchTo().window(childWindow);
				if (driver.getTitle().equalsIgnoreCase(title)) {
					System.out.println("Switched to desired child window: " + title);
					return;
				}
			}
			System.out.println("No window found with the title: " + title);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public String getTitle() {

		String title = "";

		try {
			title = getDriver().getTitle();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return title;
	}

	public boolean isMultipleSelection(WebElement dropdownElement) {
		boolean status = false;
		try {
			Select select = new Select(dropdownElement);
			if (select.isMultiple()) {
				System.out.println("This select element allows multiple selections.");
				status = true;
			} else {
				System.out.println("This select element allows single selection.");
				status = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	public void sendTextUsingJavaScript(WebElement element, String text) {
		try {
			JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
			jsExecutor.executeScript("arguments[0].value = arguments[1];", element, text);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public String removeCommaAndDollarSignFromAmount(String input) {
		try {
			String amountWithoutDollarSign = input.replace("$", "");
			return amountWithoutDollarSign.replaceAll(",", "");
		} catch (Exception e) {
			e.printStackTrace();
			return input;
		}
	}

	public List<WebElement> selectAllOptionsFromDropDown(WebElement selectDrpDwnElement) {
		try {
			Select select = new Select(selectDrpDwnElement);
			return select.getOptions();
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	public WebElement getFirstSelectedOptionFromDD(WebElement selectDrpDwnElement) {
		try {
			Select select = new Select(selectDrpDwnElement);
			return select.getFirstSelectedOption();
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	public void mouseHoverOnElement(WebElement element) {
		try {
			Actions actions = new Actions(driver);
			actions.moveToElement(element).perform();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public boolean isElementNotDisplayed(WebElement element) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			wait.until(ExpectedConditions.invisibilityOf(element));
			return true;
		} catch (NoSuchElementException e) {
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public void closeChildWindow() {
		try {
			String parentWindow = getDriver().getWindowHandle();
			Set<String> allWindowHandles = getDriver().getWindowHandles();
			for (String childWindow : allWindowHandles) {
				if (!childWindow.equalsIgnoreCase(parentWindow)) {
					getDriver().switchTo().window(childWindow);
					break;
				}
			}
			driver.close();
			driver.switchTo().window(parentWindow);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void switchToParentWindow() {
		try {
			String parentWindow = getDriver().getWindowHandle();
			Set<String> allWindowHandles = getDriver().getWindowHandles();
			for (String childWindow : allWindowHandles) {
				if (!childWindow.equalsIgnoreCase(parentWindow)) {
					getDriver().switchTo().window(parentWindow);
					break;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void switchToNewWindow() {
		try {
			getDriver().switchTo().newWindow(WindowType.WINDOW);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void switchToNewTab() {
		try {
			getDriver().switchTo().newWindow(WindowType.TAB);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void takeScreenshotOfAnWebEle(WebElement element) {
		File screenshot = element.getScreenshotAs(OutputType.FILE);
		try {
			FileUtils.copyFile(screenshot, new File("test.png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}