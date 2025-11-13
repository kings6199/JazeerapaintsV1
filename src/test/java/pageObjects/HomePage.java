package pageObjects;

import java.time.Duration;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver, Properties p) {
		super(driver, p);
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
	@FindBy(xpath=("//button[@class='check-password-login-btn pop-bnt action primary']"))
	WebElement btnContiniue;
	//
	////button[@class='check-password-login-btn pop-bnt action primary']//span[contains(text(),'Continue')]
	@FindBy(xpath="//input[@id='logpassword']")
	WebElement txtlogPassword;
	@FindBy(xpath="//button[@type='button']//span[contains(text(),'Sign In')]")
	WebElement btnLogin;
	
	@FindBy(xpath="//button[@class='password-login-btn pop-bnt action primary']//span[contains(text(),'تسجيل الدخول')]")
	WebElement btnLoginAr;
	@FindBy(className="err-msg")
	WebElement loginValidationMsgText;
	@FindBy(className=("logged-in"))
	WebElement btnMyAcc;
	@FindBy(className=("user-dropdown-items"))
	WebElement userDropdown;
	@FindBy(className=("user_logout"))
	WebElement btnLogout;
	
	@FindBy(xpath="//div[contains(text(),'Book Painter Visit for free')]")
	WebElement painterlinkInBlock;
	@FindBy(xpath="//div[contains(text(),'زيارة فني الدِهان')]")
	WebElement painterlinkInBlockAr;
	
	@FindBy(xpath="//span[normalize-space()='Interior']")
	WebElement ChkInteriorInPainterForm;
	@FindBy(xpath="//span[normalize-space()='داخلي']")
	WebElement ChkInteriorInPainterFormAr;
	
	@FindBy(id="pickVisitDate")
	WebElement btnPainterPickVisitDate;
	
	@FindBy(id="nextBtn")
	WebElement btnPainterFormNextMonth;
	
	@FindBy(css="tbody tr:nth-child(1) td:nth-child(3)")
	WebElement btnPainterFormDate;
	
	@FindBy(id="submitBtn")
	WebElement btnPainterFormAddToCart;
	
	@FindBy(className=("continue"))
	WebElement btnPainterFormContinue;
	
	
	
	
	@FindBy(xpath="//a[@href='https://mcstaging.jazeerapaints.com/sa_en/products'][normalize-space()='Products']")
	WebElement menuProducts;
	
	@FindBy(xpath="//a[@href='https://mcstaging.jazeerapaints.com/sa_ar/products'][contains(text(),'المنتجات')]")
	WebElement menuProductsAr;
	@FindBy(xpath="//span[normalize-space()='Tools']")
	WebElement menuTools;
	
	@FindBy(xpath="//span[normalize-space()='الأدوات']")
	WebElement menuToolsAr;
	@FindBy(xpath="//span[normalize-space()='Interior Walls Paints']")
	WebElement menuInteriorProducts;
	
	@FindBy(xpath="//span[contains(text(),'دهانات الجدران الداخلية')]")
	WebElement menuInteriorProductsAr;
	
	@FindBy(xpath="//span[normalize-space()='GREEN SILK']")
	WebElement greenSilkLocator;
	
	@FindBy(id="product-item-info_9846")
	WebElement greenSilkLocatorAr;
	@FindBy(xpath="//div[@class='size-qty-product']")
	WebElement lnkSizeQuantity;
	
	@FindBy(className ="sq-product-add-to-cart")
	List<WebElement> sizeButtons;
	
	
	
	@FindBy(id="size-done-button")
	WebElement sizePopupDoneBtn;
	//span[normalize-space()='Add to Cart']
	@FindBy(id="product-addtocart-button")
	WebElement groupedProductAddToCartBtn;
	

	
	
	
	
	
	@FindBy(xpath="(//button[@title='Add to Cart'])[1]")
	WebElement btnAddToCartFirstProduct;
	
			
			@FindBy(xpath="(//button[@title='أضف إلى السلة'])[1]")
			WebElement btnAddToCartFirstProductAr;
	@FindBy(xpath="//a[@class='action showcart']")
	WebElement btnMenuCart;
	@FindBy(xpath="//span[normalize-space()='View and Edit Cart']")
	WebElement btnMenuViewcart;
	@FindBy(xpath="//span[normalize-space()='عرض وتعديل السلة']")
	WebElement btnMenuViewcartAr;
	@FindBy(xpath="(//span[normalize-space()='Checkout'])[1]")
	WebElement btnCheckoutInCart;
	
	@FindBy(xpath="//button[@title='الدفع']")
	WebElement btnCheckoutInCartAr;
	@FindBy(xpath="//span[normalize-space()='Proceed to Payment']")
	WebElement btnProceedPayment;
	
	@FindBy(xpath="//span[contains(text(),'المتابعة للدفع')]")
	WebElement btnProceedPaymentAr;
	
	@FindBy(id="tabby_installments")
	WebElement lnkTabbyPayment;
	
	@FindBy(id="tamara_pay_by_instalments_4")
	WebElement lnkTamaraPayment;
	
	
	@FindBy(xpath="(//span[contains(text(),'Place Order')])[2]")
	WebElement btnTabbyPlaceOrder;
	
	@FindBy(xpath="(//span[contains(text(),'Place Order')])[3]")
	WebElement btnTamaraPlaceOrder;		
	
			
	@FindBy(xpath="(//span[contains(text(),'ادفع الآن')])[2]")
	WebElement btnTabbyPlaceOrderAr;
	
			@FindBy(xpath="(//span[contains(text(),'ادفع الآن')])[3]")
			WebElement btnTamaraPlaceOrderAr;		
			
	
	@FindBy(xpath="//input[@placeholder='Phone number']")
	WebElement txtTabbyNumber;
	
	@FindBy(xpath="//input[@placeholder='رقم الهاتف']")
	WebElement txtTabbyNumberAr;
	
	@FindBy(xpath="//button[@role='button']")
	WebElement btnTabbyNumberContinue;
	
	@FindBy(xpath="//input[@placeholder='Email']")
	WebElement txtTabbyEmail;
	
	@FindBy(xpath="//input[@placeholder='الإيميل']")
	WebElement txtTabbyEmailAr;
	
	@FindBy(xpath="//input[@name='otp-code']")
	WebElement txtTabbyOTP;
	
	@FindBy(xpath="//input[@type='checkbox']")
	WebElement ChkTabbyCondition;
	
	@FindBy(id ="btn-send-verification-code")
	WebElement btnTamaraSendCode;
	@FindBy(className ="hidden-otp-input")
	WebElement txtTamraOTPTextFeild;
	@FindBy(className ="mt-9")
	WebElement tamaraOTP;
	
	@FindBy(id ="btn-pay")
	WebElement btnTamaraPay;
	@FindBy(id ="input-field-element")
	WebElement txtTamaraCVV;
	
	
	
	@FindBy(xpath="//span[normalize-space()='Continue to payment']")
	WebElement btnTamaraContinuePayment;
	@FindBy(xpath="//span[normalize-space()='متابعة الدفع']")
	WebElement btnTamaraContinuePaymentAr;
	
	@FindBy(xpath="//button[@class='v-btn v-btn--is-elevated v-btn--has-bg theme--light v-size--x-large primary tamara-base-button mt-7 v-btn--base-rounded']")
	WebElement btnTamaraconfirmPay;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	@FindBy(xpath="//strong[@class='order-number']")
	WebElement orderNumberInThankPage;
	
	
	
	
	
	
	
	
	
	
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
		
		WebElement loginBtn = selectLangElement(btnLogin, btnLoginAr);
		waitForClickable(loginBtn);
		loginBtn.click();
		
		
		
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
	public void hoverOnProductsMenu() {
		
		WebElement menuProductslink = selectLangElement(menuProducts, menuProductsAr);
		
		Actions actions = new Actions(driver);
		actions.moveToElement(menuProductslink).perform();
	}
	
	public void clickMenuTools() {
		
		WebElement toolsMenu = selectLangElement(menuTools, menuToolsAr);
		
		waitForClickable(toolsMenu);
		toolsMenu.click();
		
	}
	
public void clickMenuInterior() {
	WebElement interiorMenu = selectLangElement(menuInteriorProducts, menuInteriorProductsAr);
	WebElement refgreenSilkLocator = selectLangElement(greenSilkLocator, greenSilkLocatorAr);
		
		waitForClickable(interiorMenu);
		interiorMenu.click();
		waitForClickable(refgreenSilkLocator);
		
	}
	
	

	public void clickFirstAddToCartTool() {
		WebElement btnAddToCartFirst = selectLangElement(btnAddToCartFirstProduct, btnAddToCartFirstProductAr);
		waitForClickable(btnAddToCartFirst);
		btnAddToCartFirst.click();
		waitForClickable(btnMenuCart);
	}
	
	
	public void clickGroupedAddToCartButton() {
		waitForClickable(groupedProductAddToCartBtn);
		scrollIntoView(groupedProductAddToCartBtn);
		waitFixedDuration(5);
		
		
		
		groupedProductAddToCartBtn.click();
		waitForClickable(btnMenuCart);
	}
	
	public void clickGreenSilk() {
		//waitFixedDuration(5);
		//scrollIntoView(greenSilkLocator);
		WebElement refgreenSilkLocator = selectLangElement(greenSilkLocator, greenSilkLocatorAr);
		waitForClickable(refgreenSilkLocator);
		refgreenSilkLocator.click();
		System.out.println("clicked on product");
		
	}
	public void clickSizeOption() {
		waitFixedDuration(5);
		waitForClickable(lnkSizeQuantity);
		lnkSizeQuantity.click();
		
	}
	
	public void slectSizes() {
		waitFixedDuration(5);
		
		waitForClickable(sizeButtons.get(0));
		
		sizeButtons.get(0).click();
		//sizeButtons.get(1).click();
		
	}
	
	
	public void clickSizepopupDoneBtn() {
		waitFixedDuration(5);
		waitForClickable(sizePopupDoneBtn);
		sizePopupDoneBtn.click();
		
	}
	
	
	
	public void clickMenuCart() {
		
		scrollIntoView(btnMenuCart);
		waitFixedDuration(5);
		waitForClickable(btnMenuCart);
		btnMenuCart.click();
	}
	public void clickMenuViewCart()
	{
		WebElement btnAddToCartFirstTool = selectLangElement(btnMenuViewcart, btnMenuViewcartAr);
		waitFixedDuration(5);
		btnAddToCartFirstTool.click();
	}
	public void clickCheckoutOnCart() {
		WebElement refbtnCheckoutOnCart = selectLangElement(btnCheckoutInCart, btnCheckoutInCartAr);
		waitFixedDuration(5);
		waitForClickable(refbtnCheckoutOnCart);
		refbtnCheckoutOnCart.click();
	}
	public void clickProceedPayment() {
		WebElement refbtnProceedPayment = selectLangElement(btnProceedPayment, btnProceedPaymentAr);
		waitFixedDuration(5);
		scrollIntoView(refbtnProceedPayment);
		waitForClickable(refbtnProceedPayment);
		waitFixedDuration(3);
		refbtnProceedPayment.click();
		waitFixedDuration(3);
	
	}
	
	
	public void selectTabbyPayment() {
		
		waitFixedDuration(3);
		lnkTabbyPayment.click();
		waitFixedDuration(3);
		
	}
public void selectTamaraPayment() {
		
		waitFixedDuration(7);
		lnkTamaraPayment.click();
		waitFixedDuration(3);
		
	}
	
public void clickTabbyPlaceOrder() {
	
	WebElement refbtnPlaceOrder = selectLangElement(btnTabbyPlaceOrder, btnTabbyPlaceOrderAr);
		
		waitFixedDuration(3);
		refbtnPlaceOrder.click();
		waitFixedDuration(5);
		
	}
public void clickTamaraPlaceOrder() {
	
	WebElement refbtnPlaceOrder = selectLangElement(btnTamaraPlaceOrder, btnTamaraPlaceOrderAr);
		
		waitFixedDuration(3);
		refbtnPlaceOrder.click();
		waitFixedDuration(5);
		
	}

	public void enterTabbyMobileNumber(String mob) {
		WebElement reftxtTabbyNumber = selectLangElement(txtTabbyNumber, txtTabbyNumberAr);
	waitFixedDuration(5);
	
	reftxtTabbyNumber.sendKeys(mob);
	
	
	}
	
	
	
	public void clickTabbyNumberContinue() {
		waitFixedDuration(3);
		btnTabbyNumberContinue.click();
		waitFixedDuration(3);	
		
	}
	
	public void clickTamaraSendCode() {
		
		waitFixedDuration(7);
		waitForClickable(btnTamaraSendCode);
		System.out.println(btnTamaraSendCode.getText());
		btnTamaraSendCode.click();
		waitFixedDuration(5);	
		
	}
	
	public void clickTamaraOTPTextFeild() {
		waitFixedDuration(3);
		txtTamraOTPTextFeild.click();
			
		
		
	}
	public String getTamaraOTP() {
		
		return  tamaraOTP.getText().replaceAll("\\D+", "");
	}
	
	
	
	
	
	public void enterTabbyEmail(String email) {
		WebElement reftxtTabbyEmail = selectLangElement(txtTabbyEmail, txtTabbyEmailAr);
		waitFixedDuration(3);
		reftxtTabbyEmail.click();
		waitFixedDuration(3);
		reftxtTabbyEmail.clear();
		reftxtTabbyEmail.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		reftxtTabbyEmail.sendKeys(Keys.DELETE);
		
	    ((JavascriptExecutor) driver).executeScript("arguments[0].value='';", reftxtTabbyEmail);
		waitFixedDuration(3);
		reftxtTabbyEmail.sendKeys(email);
		
		
		}
	
	public void enterTabbyOTP(String otp) {
		waitFixedDuration(3);
		
		txtTabbyOTP.sendKeys(otp);
		
		
		
		}
	public void clickTabbyCheckbox() {
			waitFixedDuration(3);
			ChkTabbyCondition.click();
					
			
		}
	public String showOrderNumberOnThankPage() {
		
		waitFixedDuration(3);
		
		return orderNumberInThankPage.getText();
	}
	
	
	public void enterTamaraOTP() {
		waitFixedDuration(3);
		txtTamraOTPTextFeild.click();
		waitFixedDuration(3);
		txtTamraOTPTextFeild.sendKeys(getTamaraOTP());
		waitForClickable(btnTamaraSendCode);
				
		
	}
	public void clickTamaraContinuePay() {
		
		WebElement refvar = selectLangElement(btnTamaraContinuePayment, btnTamaraContinuePaymentAr);
		
		waitFixedDuration(3);
		waitForClickable(refvar);
		
		refvar.click();
				
		
	}
	
	
	public void clickTamaraPay() {
		waitFixedDuration(3);
		btnTamaraPay.click();
				
		
	}
	
	public void enterTamaraCVV() {
		waitFixedDuration(3);
		txtTamaraCVV.click();
		waitFixedDuration(3);
		txtTamaraCVV.sendKeys("100");
				
		
	}
	
	public void clickTamaraPayConfirm() {
		waitFixedDuration(3);
		waitForClickable(btnTamaraconfirmPay);
		btnTamaraconfirmPay.click();
		waitFixedDuration(25);
		
		//waitForClickable(orderNumberInThankPage);
		
	}
	
	
	
	
	
	
	
	public void clickPainterOnHomePage() {
		WebElement refvar = selectLangElement(painterlinkInBlock, painterlinkInBlockAr);
		waitFixedDuration(3);
		scrollIntoView(refvar);
		waitForClickable(refvar);
		waitFixedDuration(3);
		refvar.click();
		
	}
	public void clickInteriorInPainterForm() {
		WebElement refvar = selectLangElement(ChkInteriorInPainterForm, ChkInteriorInPainterFormAr);
		waitFixedDuration(3);
		scrollIntoView(refvar);
		waitForClickable(refvar);
		waitFixedDuration(3);
		refvar.click();
		
		
	}
	public void clickPainterVisitDateButton() {
		waitFixedDuration(3);
		btnPainterPickVisitDate.click();
		
	}
	public void clickNextMonthInPainterForm() {
		waitFixedDuration(3);
		btnPainterFormNextMonth.click();
		
	}
	public void SelectDateInPainterForm() {
		waitFixedDuration(3);
		btnPainterFormDate.click();
		
	}
	public void ClickPainterAddToCartButton() {
		waitFixedDuration(3);
		scrollIntoView(btnPainterFormAddToCart);
		waitForClickable(btnPainterFormAddToCart);
		waitFixedDuration(3);
		btnPainterFormAddToCart.click();
		
	}
	public void ClickPainterContinueButton() {
		waitFixedDuration(3);
		btnPainterFormContinue.click();
		
	}
	public void makePayment() {
        String payMethod = System.getProperty("paymethod", p.getProperty("paymethod")).trim().toUpperCase();
       // logger.info("Selected Pay Method: " + payMethod);

        switch (payMethod) {
            case "TABBY":
                tabbyPayment();
                break;

            case "TAMARA":
                tamaraPayment();
                break;

            case "CARD":
                cardPayment();
                break;

            default:
                throw new IllegalArgumentException("Unsupported paymethod: " + payMethod);
        }
    }
	
	private void tabbyPayment() {
       // logger.info("Executing Tabby Payment Flow...");
        selectTabbyPayment();
        clickTabbyPlaceOrder();
        enterTabbyMobileNumber("500000001");
        clickTabbyNumberContinue();
        enterTabbyEmail("otp.success@tabby.ai");
        clickTabbyNumberContinue(); // same button for both email and number on tabby
        enterTabbyOTP("8888");
        clickTabbyCheckbox();
        clickTabbyNumberContinue();
        clickTabbyNumberContinue();
      //  logger.info("Tabby Payment completed successfully");
    }
	private void tamaraPayment() {
//	    logger.info("Executing Tamara Payment Flow...");
	    try {
        selectTamaraPayment();
    clickTamaraPlaceOrder();
    clickTamaraSendCode();
    clickTamaraOTPTextFeild();
    enterTamaraOTP();
    clickTamaraContinuePay();
    clickTamaraPay();
    enterTamaraCVV();
    clickTamaraPayConfirm();
//	        enterTamaraOTP("000000");
//	        clickTamaraConfirm();
//	        logger.info("Tamara Payment completed successfully");
	    } catch (Exception e) {
   //     logger.error("Tamara Payment failed: " + e.getMessage());
        throw e;
	    }
	}

	private void cardPayment() {
//	    logger.info("Executing Card Payment Flow...");
//	    try {
//	        selectCardPayment();
//	        clickPlaceOrder();
//	        enterCardNumber("4111111111111111");
//	        enterCardExpiry("12/28");
//	        enterCardCVV("123");
//	        clickCardPayNow();
//	        logger.info("Card Payment completed successfully");
//	    } catch (Exception e) {
//	        logger.error("Card Payment failed: " + e.getMessage());
//	        throw e;
//	    }
	}
	
	
	
	
	

}

 
