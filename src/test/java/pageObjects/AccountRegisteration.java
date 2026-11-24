package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class AccountRegisteration extends BasePage {

	public AccountRegisteration(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath="//h2//b[contains(text(),'Enter Account Information')]")
	WebElement regPageMsg;

	@FindBy(xpath = "//div[@class='radio']//span//input[@id='id_gender1']")
	WebElement title;

	@FindBy(xpath = "//div[@class='required form-group']//input[@id='password']")
	WebElement txtPwd;

	@FindBy(xpath = "//div[@class='form-group']//div//div//div//select[@id='days']")
	WebElement dobDay;

	@FindBy(xpath = "//div[@class='form-group']//div//div//div//select[@id='months']")
	WebElement dobMonth;

	@FindBy(xpath = "//div[@class='form-group']//div//div//div//select[@id='years']")
	WebElement dobYear;

//	@FindBy(xpath = "//div[@class='checkbox']//div//span//input[@id='optin']")
//	WebElement checkboxOffer;

	@FindBy(xpath = "//p[@class='required form-group']//input[@id='first_name']")
	WebElement txtFrstName;

	@FindBy(xpath = "//p[@class='required form-group']//input[@id='last_name']")
	WebElement txtLastName;

	@FindBy(xpath = "//p[@class='form-group']//input[@id='company']")
	WebElement txtCompany;

	@FindBy(xpath = "//p[@class='required form-group']//input[@id='address1']")
	WebElement txtAddress;

	@FindBy(xpath = "//p[@class='required form-group']//select[@id='country']")
	WebElement Country;

	@FindBy(xpath = "//p[@class='required form-group']//input[@id='state']")
	WebElement txtState;

	@FindBy(xpath = "//p[@class='required form-group']//input[@id='city']")
	WebElement txtCity;

	@FindBy(xpath = "//p[@class='required form-group']//input[@id='zipcode']")
	WebElement txtZipcode;

	@FindBy(xpath = "//p[@class='required form-group']//input[@id='mobile_number']")
	WebElement txtMobileNo;

	@FindBy(xpath = "//div[@class='login-form']//form//button[contains(text(),'Create Account')]")
	WebElement createAcct;

	@FindBy(xpath = "//p[contains(text(),'Congratulations! Your new account has been successfully created!')]")
	WebElement confirmMsg;
	
	public String regPageGetMsg()
	{
		try {
		return(regPageMsg.getText());
		}
		catch(Exception e)
		{
			return e.getMessage();
		}
	}
	
	public void titleBtn() {
		title.click();
	}

	public void pwdBtn(String Newpwd) {
		txtPwd.sendKeys(Newpwd);
	}

	public void selectDOB(int day, String month, String year) {
		// select class for dob
		// dobDay
		Select dropdownDay = new Select(dobDay);
		dropdownDay.selectByIndex(day);

		Select dropdownMonth = new Select(dobMonth);
		dropdownMonth.selectByVisibleText(month);

		Select dropdownYear = new Select(dobYear);
		dropdownYear.selectByValue(year);
	}

//	public void checkboxOfferBtn() {  //was getting error ElementClickInterceptedException
//		checkboxOffer.click();
//	}

	public void frstNameBtn(String frstName) {
		txtFrstName.sendKeys(frstName); // p.getproperties name from config file
	}

	public void lastNameBtn(String lastName) {
		txtLastName.sendKeys(lastName);
	}

	public void companyBtn(String company) {
		txtCompany.sendKeys(company);
	}

	public void addressBtn(String address) {
		txtAddress.sendKeys(address);
	}

	public void countryBtn(String country) {
		// select class for country
		Select dropdownCountry = new Select(Country);
		dropdownCountry.selectByVisibleText(country);

	}

	public void stateBtn(String state) {
		txtState.sendKeys(state);
	}

	public void cityBtn(String city) {
		txtCity.sendKeys(city);
	}

	public void zipcodeBtn(String zipcode) {
		txtZipcode.sendKeys(zipcode);
	}

	public void mobileNoBtn(String mobileNo) {
		txtMobileNo.sendKeys(mobileNo);
	}

	public void createAcctBtn() {
		logger.info("Clicking on create account button..");
		createAcct.click();
	}

	public String confirmAcctMsg() {
		try {
			return (confirmMsg.getText());
		} catch (Exception e) {
			return e.getMessage();
		}

	}
}
