package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LandingPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class JazeeraTC02_LoginDDT extends BaseClass{

@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class) // getting data provider from different class
	
	public void verify_loginDTT(String email,String pwd,String exp) {
	logger.info("******** Starting lognindtt *************");
	
	LandingPage lp = new LandingPage(driver,p);
	lp.EveryoneHomeClick();
	logger.info("******** clicked on everyone home*************\"");
	lp.clickAcceptCoockie();
	logger.info("******** accept cookies clicked*************\"");
	HomePage hp = new HomePage(driver,p);
	
	hp.clickSignIn();
	logger.info("******** sign in clicked on menu*************\"");
	
	hp.setMobileEmail(email);
	logger.info("******** entered email*************\"");
	hp.clickLoginContinue();
	logger.info("********clciked on continue button *************\"");
	if(hp.isEmailInvalidMessageDisplayed()) {
	    Assert.fail("Email is not registered or invalid: " + email);
	}
	
	
	hp.setLogInPwd(pwd);
	logger.info("******** entered password*************\"");
	hp.clickLogIn();
	logger.info("******** clciked on login*************\"");
	
	hp.clickMyAcc();
	
	 boolean loginStatus = hp.isUserLoggedIn();
	
	// Assert.assertTrue(loginStatus, "Login failed: User dropdown not visible.");
	 
	 if(exp.equalsIgnoreCase("Valid")) {
		    Assert.assertTrue(loginStatus, "Login failed for valid credentials!");
		    hp.clickLogOut();
		} else if(exp.equalsIgnoreCase("Invalid")) {
		    Assert.assertFalse(loginStatus, "Login succeeded with invalid credentials!");
		}
		
	
	
	

	
}
	
}
