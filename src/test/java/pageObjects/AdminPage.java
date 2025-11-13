package pageObjects;

import java.util.NoSuchElementException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AdminPage extends BasePage {

	public AdminPage(WebDriver driver, Properties p) {
		super(driver, p);
		
		
//		driver.findElement(By.id("username")).sendKeys("mburra@jazeeratech.in");
//    	driver.findElement(By.id("login")).sendKeys("T@st6199");
//    	driver.findElement(By.xpath("//span[normalize-space()='Sign in']")).click();
//    	driver.findElement(By.xpath("//div[normalize-space()='"+ orderNumber +"']")).click();
    	
	}
	@FindBy(id="username")
	WebElement txtAdminUser;
	@FindBy(id="login")
	WebElement txtAdminPass;
	@FindBy(xpath="//span[normalize-space()='Sign in']")
	WebElement btnAdminSignIn;
	
	
	@FindBy(css="body tr:nth-child(1) td:nth-child(2) div:nth-child(1)")
	WebElement lnkViewOrder;
	@FindBy(id="order_status")
	WebElement txtOrderStatus;
	
			@FindBy(xpath="//body[1]/div[2]/main[1]/div[2]/div[1]/div[1]/div[1]/div[1]/section[1]/div[2]/div[1]/div[2]/table[1]/tbody[1]/tr[6]/td[1]")
			WebElement txtOTOSync;
	
	public void adminLogin(String user, String pass) {
        waitForVisibility(txtAdminUser);
        txtAdminUser.sendKeys(user);
        txtAdminPass.sendKeys(pass);
        btnAdminSignIn.click();
    }
	public String getOrderStatus() {
        waitForVisibility(txtOrderStatus);
        return txtOrderStatus.getText().trim();
    }
	 public String getSyncToOto() {
	        waitForVisibility(txtOTOSync);
	        return txtOTOSync.getText().trim();
	    }
	
	
	public void openOrder(String orderNumber) {
        String xpath = String.format("//div[normalize-space()='%s']", orderNumber);
        WebElement orderElement = driver.findElement(By.xpath(xpath));
        System.out.println("🔍 Trying to click order: " + orderNumber + " using XPath: " + xpath);
        waitFixedDuration(5);
        scrollIntoView(orderElement);
        waitForClickable(orderElement);
        waitFixedDuration(5);
        orderElement.click();
        System.out.println("✅ Clicked order successfully: " + orderNumber);
    }
	public void closePopupIfVisible() {
	    try {
	        // Try to find the popup close button
	    	waitFixedDuration(5);
	        WebElement closeBtn = driver.findElement(By.cssSelector("button.action-close[data-role='closeBtn']"));

	        if (closeBtn.isDisplayed()) {
	            scrollIntoView(closeBtn);
	            waitForClickable(closeBtn);
	            closeBtn.click();
	            System.out.println("✅ Closed popup successfully.");
	        }
	    } catch (NoSuchElementException e) {
	        // Popup not found → ignore
	        System.out.println("ℹ️ No popup to close.");
	    } catch (Exception e) {
	        System.out.println("⚠️ Failed to close popup: " + e.getMessage());
	    }
	}
	public void openOrder() {
		waitForClickable(lnkViewOrder);
		 waitFixedDuration(5);
		 scrollIntoView(lnkViewOrder);
		System.out.println(lnkViewOrder.getText()); 
		lnkViewOrder.click();
	}
	


}
