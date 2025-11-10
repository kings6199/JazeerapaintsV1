package testCases;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LandingPage;
import testBase.BaseClass;

public class SignUpTest extends BaseClass{
	
	
	@Test
	public void verifySignUp() {
		
	LandingPage lp = new LandingPage(driver,p);
	lp.EveryoneHomeClick();
	lp.clickAcceptCoockie();
	
	HomePage hp = new HomePage(driver,p);
	
	hp.clickSignIn();
	hp.clickCreateAcc();
	logger.info("create accocunt clicked");
	hp.enterFullName("Mahesh Automation");
	hp.enterMobileNum("552408885");
	hp.enterEmail("maheshgoudb619@gmail.com");
	hp.enterPassword("M@hesh61999");
	hp.clickContinue();
	 driver.switchTo().newWindow(WindowType.TAB);
     driver.get("https://mcstaging.jazeerapaints.com/admin/mobilelogin/index/index/");
	driver.findElement(By.id("username")).sendKeys("mburra@jazeeratech.in");
	driver.findElement(By.id("login")).sendKeys("T@st6199");
	driver.findElement(By.xpath("//span[normalize-space()='Sign in']")).click();
	WebElement latestOtpDiv = driver.findElement(By.cssSelector("tbody tr:nth-child(1) td:nth-child(6) div:nth-child(1)"));
	String logText = latestOtpDiv.getText();
	System.out.println("Latest OTP log: " + logText);
	String otpadmin = logText.replaceAll("\\D", "");  // "712584"
	otpadmin = otpadmin.substring(0, 6);
	System.out.println("✅ OTP: " + otpadmin);
	// Get all open window handles
	ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

	// Switch to the first tab (signup page)
	driver.switchTo().window(tabs.get(0));

	
	hp.enterOTP(otpadmin);
	hp.clickSubmit();
	String SuccessSignupText =  hp.signUpSuccessMsg();
	AssertJUnit.assertEquals(SuccessSignupText, "You're all set after a successful registration!");
	}

}
