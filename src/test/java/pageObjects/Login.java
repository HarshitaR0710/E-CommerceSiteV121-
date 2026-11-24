package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class Login extends BasePage {

	public Login(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//div[@class='login-form']//form//input[@placeholder='Email Address']")
	WebElement loginEmail;

	@FindBy(xpath = "//div[@class='login-form']//form//input[@placeholder='Password']")
	WebElement loginPwd;

	@FindBy(xpath = "//div[@class='login-form']//form//button[contains(text(),'Login')]")
	WebElement login;

	@FindBy(xpath = "//div[@class='signup-form']//form//input[@placeholder='Name']")
	WebElement signupNewUserName;

	@FindBy(xpath = "//div[@class='signup-form']//form//input[@placeholder='Email Address']")
	WebElement signupNewUserEmail;

	@FindBy(xpath = "//div[@class='signup-form']//form//button[contains(text(),'Signup')]")
	WebElement signupBtn;
	
	

	public void loginEmailBtn(String email) {
		logger.info("Entering email: " + email);
		loginEmail.sendKeys(email);
	}

	public void loginPwdBtn(String pwd) {
		logger.info("Entering pwd: ");
		loginPwd.sendKeys(pwd);
	}

	public void loginBtn() {
		logger.info("Clicking on login button...");
		login.click();
	}

	public void signupNewUserNameBtn(String name) {
		signupNewUserName.sendKeys(name); //alpha random -- this I'm getting from config file now
	}

	public void signupNewUserEmailBtn(String email) {
		//randomAlphaNumeric str = new randomAlphaNumeric();  -- added in its test case
	
		signupNewUserEmail.sendKeys(email); //alpha random numeric
	}

	public void signupBtn() {
		signupBtn.click();
	}
	@FindBy(xpath="//h2[contains(text(),'Login to your account')]")
	WebElement loginPagemsg;
	public String loginPage()
	{
		try {
			return(loginPagemsg.getText());
		}
		catch(Exception e)
		{
			return(e.getMessage());
		}
	}

}
