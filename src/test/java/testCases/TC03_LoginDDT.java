package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.Login;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC03_LoginDDT extends BaseClass {

	@Test(dataProvider = "Login", dataProviderClass = DataProviders.class, groups = "Datadriven")
	public void verify_login_ddt(String email, String pwd, String res) { // exp = expected result(this is from excel
																			// file 3rd column which will be used for
																			// comparison)
		try {
			logger.info("------Starting TC03_LoginDDT class");

			HomePage hp = new HomePage(driver);
			hp.clickLogin();

			logger.info("Landed on login page");
			Login lp = new Login(driver);
			lp.loginEmailBtn(email);
			lp.loginPwdBtn(pwd);
			lp.loginBtn();

			MyAccountPage acc = new MyAccountPage(driver);
			boolean targetPage = acc.isUserLoggedIn();
			logger.info("Expected result from Excel: " + res);
			logger.info("Actual login status: " + targetPage);

			if (res.equalsIgnoreCase("Valid")) {
				if (targetPage == true) {
					acc.clickLogout();
					Assert.assertTrue(true);
					logger.info("Valid credentials -- logging out");

				} else {
					// logger.info("Invalid credentials");
					Assert.assertTrue(false, "Valid credentials but login failed"); // -- how to get logs for failures? -- coming in
																		// extent report but not in console
					// logger.info("Invalid credentials");
				}
			}
			if (res.equalsIgnoreCase("Invalid")) {
				if (targetPage == true) {
					acc.clickLogout();
					Assert.assertTrue(false, "Invalid credentials but login was successful");
					// logger.info("Invalid credentials");
				}
			 else {
				Assert.assertTrue(true);
				logger.info("Invalid credentials -- login failed as expected");
				// logger.info("Valid credentials -- logging out");
			}
		}}
//		catch (Exception e) {
//			// Assert.fail("Invalid credentials -- Login got failed!!");
//			Assert.fail();
			catch (Exception e) {
			    logger.error("Exception occurred: ", e);
			    Assert.fail("Test failed due to exception: " + e.getMessage());
	//		}
		} finally {
			logger.info("------Finished TC03_LoginDDT class");
		}
	}

}
