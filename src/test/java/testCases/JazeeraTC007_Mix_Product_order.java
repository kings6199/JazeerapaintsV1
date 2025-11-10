package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LandingPage;
import testBase.BaseClass;

public class JazeeraTC007_Mix_Product_order extends BaseClass {
	
	@Test
	public void orderMixProductsAndPainter() {
			
			logger.info("******** JazeeraTC01_LogIn_Test Started *************");	
			
			try {
			LandingPage lp = new LandingPage(driver,p);
			lp.EveryoneHomeClick();
			logger.info("******** clicked on everyone home*************\"");
			lp.clickAcceptCoockie();
			logger.info("******** accept cookies clicked*************\"");
			HomePage hp = new HomePage(driver,p);
			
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
			
			//hp.clickLogOut();
			
			// Assert.assertTrue(loginStatus, "Login failed: User dropdown not visible.");
			
			hp.clickPainterOnHomePage();
			hp.clickInteriorInPainterForm();
			hp.clickPainterVisitDateButton();
			hp.clickNextMonthInPainterForm();
			hp.SelectDateInPainterForm();
			hp.ClickPainterAddToCartButton();
			
			hp.ClickPainterContinueButton();
			
			hp.hoverOnProductsMenu();
			hp.clickMenuInterior();
			hp.clickGreenSilk();
			hp.clickSizeOption();
			hp.slectSizes();
			hp.clickSizepopupDoneBtn();
			hp.clickGroupedAddToCartButton();
			
			hp.hoverOnProductsMenu();
			hp.clickMenuTools();
			hp.clickFirstAddToCartTool();
			hp.clickMenuCart();
			hp.clickMenuViewCart();
			
			hp.clickCheckoutOnCart();
			hp.clickProceedPayment();
			hp.selectTabbyPayment();
			hp.clickPlaceOrder();
			hp.enterTabbyMobileNumber("500000001");
			hp.clickTabbyNumberContinue();
			hp.enterTabbyEmail("otp.success@tabby.ai");
			hp.clickTabbyNumberContinue(); // same button for both email and number on tabby
			hp.enterTabbyOTP("8888");
			hp.clickTabbyCheckbox();
			hp.clickTabbyNumberContinue();
			hp.clickTabbyNumberContinue();
			hp.showOrderNumberOnThankPage();
		
			
			}
			catch(Exception e) {
				
			}
			logger.info("******** JazeeraTC01_LogIn_Test  Completed*************\"");
			
			
		}
		

}
