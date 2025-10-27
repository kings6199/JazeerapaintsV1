package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LandingPage;
import testBase.BaseClass;

public class JazeeraTC01_LogIn_Test extends BaseClass {
	
	@Test
	public void login() {
		
		logger.info("******** JazeeraTC01_LogIn_Test Started *************");	
		
		try {
		LandingPage lp = new LandingPage(driver);
		lp.EveryoneHomeClick();
		logger.info("******** clicked on everyone home*************\"");
		lp.clickAcceptCoockie();
		logger.info("******** accept cookies clicked*************\"");
		HomePage hp = new HomePage(driver);
		
		hp.clickSignIn();
		logger.info("******** sign in clicked on menu*************\"");
		
		hp.setMobileEmail(p.getProperty("email"));
		logger.info("******** entered email*************\"");
		hp.clickLoginContinue();
		logger.info("********clciked on continue button *************\"");
		hp.setLogInPwd(p.getProperty("password"));
		logger.info("******** entered password*************\"");
		hp.clickLogIn();
		logger.info("******** clciked on login*************\"");
		
		hp.clickMyAcc();
		
		 boolean loginStatus = hp.isUserLoggedIn();
		
		
		hp.clickMyAcc();
		
		hp.clickLogOut();
		
		 Assert.assertTrue(loginStatus, "Login failed: User dropdown not visible.");
		
	
		
		}
		catch(Exception e) {
			Assert.fail();
		}
		logger.info("******** JazeeraTC01_LogIn_Test  Completed*************\"");
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
