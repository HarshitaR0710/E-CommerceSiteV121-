package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {

	public MyAccountPage(WebDriver driver) {
		super(driver);

	}

	@FindBy(xpath = "//a[contains(., 'Logged in as ')]")
	WebElement loggedInMsg;

	public boolean isUserLoggedIn() {
		try {

			logger.info("Checking if user is logged in... ");
			return loggedInMsg.isDisplayed();

		} catch (Exception e) {
			return false;
		}
	}

	@FindBy(xpath = "//a[@href='/logout']")
	WebElement lnkLogout;

	public void clickLogout() {
		logger.info("Clicking on logout button... ");
		lnkLogout.click();
	}

}
