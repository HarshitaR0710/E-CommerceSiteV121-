package testCases;

import static org.testng.Assert.fail;

import java.util.Properties;

import org.testng.Assert;
import org.testng.annotations.Test;

//import freemarker.log.Logger;
import pageObjects.AccountRegisteration;
import pageObjects.HomePage;
import pageObjects.Login;
import testBase.BaseClass;

public class TC01_RegisterationTest extends BaseClass{
	
	
	@Test(groups = {"Smoke", "Master"})
	public void verifyRegisteration()
	{
		try
		{
			logger.info("-------------Starting TC01_RegisterationTest----------------");
		
		
		
		HomePage hp=new HomePage(driver);
		hp.clickLogin();
		
		//assert check if landed on login page
		logger.info("User landed on Login Page");
		
		//Properties p = new Properties()
		Login lp = new Login(driver);
		String loginPageConfMsg=lp.loginPage();
		Assert.assertEquals(loginPageConfMsg, "Login to your account", "Confirmation message mismatch");
	
		lp.signupNewUserNameBtn(p.getProperty("name"));
		String email=randomString()+"@mailinator.com";
		System.out.println("Email is: "+email);
		lp.signupNewUserEmailBtn(email);
		lp.signupBtn();
		
		//assert check if landed on registration page  -- need to add
		logger.info("SignUp done! User landed on Registeration Page");
		AccountRegisteration reg = new AccountRegisteration(driver);
		String regPageConfMsg=reg.regPageGetMsg();
		Assert.assertEquals(regPageConfMsg,"ENTER ACCOUNT INFORMATION", "Confirmation message mismatch");
		reg.titleBtn();
		String pwd=randomNumeric();
		reg.pwdBtn(pwd);// -- will get from random method and will store it also somewhere  -- done
		System.out.println("Password is: "+pwd);
		reg.selectDOB(7,"October","1996");// -- this is our select method
		//reg.checkboxOfferBtn();
		reg.frstNameBtn(p.getProperty("frstName"));
		reg.lastNameBtn(p.getProperty("lastName"));
		reg.companyBtn(p.getProperty("company"));
		reg.addressBtn(p.getProperty("address"));
		reg.countryBtn("United States"); // select method
		reg.stateBtn(p.getProperty("state"));
		reg.cityBtn(p.getProperty("city"));
		reg.zipcodeBtn(p.getProperty("zipcode"));
		reg.mobileNoBtn(p.getProperty("mobileNo"));
		reg.createAcctBtn();
		
		//assert check if account created  -- need to add  --done
		
		String confmsg=reg.confirmAcctMsg();
		//Assert.assertEquals(confmsg,"Congratulations! Your new account has been successfully created!User signup services", "Confirmation message mismatch");
		//Assert.assertEquals(confmsg,"Congratulations! Your new account has been successfully created", "Confirmation message mismatch");  //sometimes we get this msg or above -- to handle this issue I added 
		Assert.assertTrue(confmsg.contains("Congratulations! Your new account has been successfully created"), "Confirmation message mismatch"+confmsg);
		}
		catch (Exception e)
		{
			Assert.fail("Registeration failed!!" +e.getMessage());
			
		}
		finally
		{
			
			logger.info("Registeration done!!");
			logger.info("---------------Finished TC01_RegisterationTest----------------");
		}
		
		
		
	}
	

}
