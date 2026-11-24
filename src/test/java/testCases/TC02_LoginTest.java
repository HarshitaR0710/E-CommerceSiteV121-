package testCases;

import testBase.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegisteration;
import pageObjects.HomePage;
import pageObjects.Login;
import pageObjects.MyAccountPage;

public class TC02_LoginTest extends BaseClass {

	@Test(groups = {"Sanity", "Master"})
	public void verify_login() {
		logger.info("-----------Starting TC_02_LoginTest---------------");
		try {

			HomePage hp=new HomePage(driver);
			hp.clickLogin();
			
			
			Login lp = new Login(driver);
			lp.loginEmailBtn(p.getProperty("email"));  //if we want from property file
			//or
//			String loginPageConfMsg=lp.loginPage();
//			Assert.assertEquals(loginPageConfMsg,"Login to your account","Confirmation message mismatch");
//			String email=randomString()+randomNumeric()+"@mailinator.com";  //if we want random email
//			lp.loginEmailBtn(email);
			lp.loginPwdBtn(p.getProperty("pwd"));
			lp.loginBtn();
			
//			AccountRegisteration reg = new AccountRegisteration(driver);
//			String regMsg=reg.regPageGetMsg();
//			//Assert.assertTrue(regMsg.contains("Enter Account Information"),"User was not able to login" +regMsg);
//			Assert.assertEquals(regMsg,"Enter Account Information", "Confirmation message mismatch");
			
			MyAccountPage acc = new MyAccountPage(driver);
			Assert.assertTrue(acc.isUserLoggedIn(),"User is not logged in successfully!!");
			logger.info("User is logged in successfully!!");

		} catch (Exception e) {
			Assert.fail("User is not logged in successfully!!");  //no msg added thats why console doesnt show anything
		}
		logger.info("****** Finished TC_02_LoginTest *****");

	}

}
