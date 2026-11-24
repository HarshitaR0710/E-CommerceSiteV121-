package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}

	@FindBy(xpath="//a[@href='/login']")
	WebElement lnkLogin;
	
	public void clickLogin()
	{
		logger.info("Clicking on logging button... ");
		lnkLogin.click();
	}
	
	
	@FindBy(xpath="//a[@href='/products']")
	WebElement lnkProducts;
	
	public void clickProducts()
	{
		lnkProducts.click();
	}
}
