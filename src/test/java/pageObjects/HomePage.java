package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	@FindBy(className= "mt_signin")
	WebElement signInLink;
	@FindBy(id = "emailmobilenumber")
	WebElement txtMobEmailFeild;
	@FindBy(className="create-acc-title")
	WebElement lnkCreateAcc;
	@FindBy(id="fullname")
	WebElement txtFullName;
	@FindBy(id="regmobilenumber")
	WebElement txtnumber;
	@FindBy(id="email")
	WebElement txtemail;
	@FindBy(id="password")
	WebElement txtPassword;
	@FindBy(xpath="//button[@class='create-account-btn pop-bnt action primary']")
	WebElement btnContinue;
	@FindBy(id="registerotp")
	WebElement txtOTP;
	@FindBy(xpath="//span[normalize-space()='Submit']")
	WebElement otpSubmit;
	@FindBy(css=(".newuser-success"))
	WebElement txtSignUpSuccessMessage;
	@FindBy(xpath=("//button[@class='check-password-login-btn pop-bnt action primary']//span[contains(text(),'Continue')]"))
	WebElement btnContiniue;
	@FindBy(xpath="//input[@id='logpassword']")
	WebElement txtlogPassword;
	@FindBy(xpath="//button[@type='button']//span[contains(text(),'Sign In')]")
	WebElement btnLogin;
	@FindBy(className="err-msg")
	WebElement loginValidationMsgText;
	@FindBy(className=("logged-in"))
	WebElement btnMyAcc;
	@FindBy(className=("user-dropdown-items"))
	WebElement userDropdown;
	@FindBy(className=("user_logout"))
	WebElement btnLogout;
	
	
	
	public void clickSignIn() {
		waitForClickable(signInLink);
		 signInLink.click();
	 }
	public void setMobileEmail( String mobOrEmail) {
		waitForVisibility(txtMobEmailFeild);
		waitForClickable(txtMobEmailFeild);
		txtMobEmailFeild.clear();
		txtMobEmailFeild.sendKeys(mobOrEmail);
		 wait.until(driver -> txtMobEmailFeild.getAttribute("value").equals(mobOrEmail));
	}
	public void clickCreateAcc() {
		waitForClickable(lnkCreateAcc);
		lnkCreateAcc.click();	
		}
	public void enterFullName(String fullName) {
		waitForVisibility(txtFullName);
		txtFullName.sendKeys(fullName);
		}
	public void enterMobileNum(String regMobileNumber) {
		waitForVisibility(txtnumber);
		txtnumber.sendKeys(regMobileNumber);
		}
	public void enterEmail(String email) {
		waitForVisibility(txtemail);
		txtemail.sendKeys(email);
		}
	public void enterPassword(String passWord) {
		waitForVisibility(txtPassword);
		txtPassword.sendKeys(passWord);
		}
	public void clickContinue() {
		waitForClickable(btnContinue);
		btnContinue.click();	
		}
	public void enterOTP(String otp) {
		waitForVisibility(txtOTP);
		txtOTP.sendKeys(otp);
		}
	public void clickSubmit() {
		waitForClickable(otpSubmit);
		otpSubmit.click();	
		}
	public String signUpSuccessMsg() {
	    try {
	    	waitForVisibility(txtSignUpSuccessMessage);
	        return txtSignUpSuccessMessage.getText().trim();
	    } catch (Exception e) {
	        return e.getMessage();
	    }
	}
	
	public void setLogInPwd(String pwd) {
		//wait.until(driver -> txtlogPassword.isDisplayed() && txtlogPassword.isEnabled());
	    txtlogPassword.clear();
		txtlogPassword.sendKeys(pwd);	
		
	}
	public void clickLogIn() {
		waitForClickable(btnLogin);
		btnLogin.click();
		
		
		
		}
//	public void clickLoginContinue() {
//		waitForClickable(btnContiniue);
//		btnContiniue.click();
//		 try {
//		        Thread.sleep(4000); // 3 seconds
//		    } catch (InterruptedException e) {
//		        e.printStackTrace();
//		    }
//		
//	}
	
//	public void clickLoginContinue() {
//        waitForClickable(btnContiniue);
//        btnContiniue.click();
//        // Wait until the password field or validation message appears
//        waitForVisibility(txtlogPassword);
//    }
//	
	
	public void clickLoginContinue() {
	    waitForClickable(btnContiniue);
	    btnContiniue.click();

	    // Wait until either password field or invalid email message is visible
	    wait.until(driver -> {
	        try {
	            return txtlogPassword.isDisplayed() || loginValidationMsgText.isDisplayed();
	        } catch (Exception e) {
	            return false;
	        }
	    });
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
//	public Boolean isUserLoggedIn() {
//		try {
//			waitForVisibility(btnLogout);
//			 try {
//			        Thread.sleep(4000); // 3 seconds
//			    } catch (InterruptedException e) {
//			        e.printStackTrace();
//			    }
//				return true;
//		}catch(Exception e) {
//			return false;
//		}
//		
//	}
	
	public Boolean isUserLoggedIn() {
	    try {
	        // Wait up to 10 seconds for the logout button to be visible
	        waitForVisibility(btnLogout);
	        waitForClickable(btnLogout);
	        System.out.println("user logged in");
	        return true;
	    } catch (Exception e) {
	        return false;
	    }
	}

	
	
	
	
	public void clickMyAcc() {
		
		waitForOverlayToDisappear();
		waitForClickable(btnMyAcc);
		btnMyAcc.click();
	 }
	public void clickLogOut() {
		waitForClickable(btnLogout);
		btnLogout.click();
		//LandingPage lp = new LandingPage(driver);
		//waitForVisibility(lp.everyoneHomePage);
	 }
	
	public boolean isEmailInvalidMessageDisplayed() {
	    try {
	    	
	        waitForVisibility(loginValidationMsgText);
	        String msg = loginValidationMsgText.getText().trim();
	        System.out.println("Validation message shown: " + msg);
	        return msg.equalsIgnoreCase("Invalid email or password"); // match your exact message
	    } catch (Exception e) {
	        return false; // element not visible means email is valid
	    }
	}
//	
	
	
	
	
	
	
	
	
	

}

 
