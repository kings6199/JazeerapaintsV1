package testCases;

import org.openqa.selenium.WindowType;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AdminPage;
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
			hp.makePayment();
			//String orderNumber = hp.showOrderNumberOnThankPage();
			
			driver.switchTo().newWindow(WindowType.TAB);
	        driver.get("https://mcstaging.jazeerapaints.com/admin/sales/order/");
	        AdminPage ap = new AdminPage(driver, p);
	        ap.adminLogin("mburra@jazeeratech.in", "T@st6199");
	       ap.closePopupIfVisible();
	       // ap.openOrder(orderNumber);;
	        ap.openOrder();
	     // Step 4: Get details
	        String orderStatus = ap.getOrderStatus();
	        String syncToOto = ap.getSyncToOto();

	        // Step 5: Assertions
	        System.out.println("Order Status: " + orderStatus);
	        System.out.println("Sync To OTO: " + syncToOto);
	        
	        Assert.assertEquals(orderStatus, "Processing", "Order should be in Processing state");
	        Assert.assertEquals(syncToOto, "NO", "Order should not be synced to OTO");
		
		
			
			}
			catch(Exception e) {
				
			}
			logger.info("******** JazeeraTC01_LogIn_Test  Completed*************\"");
			
			
		}
		

}
