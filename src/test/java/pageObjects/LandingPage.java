package pageObjects;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LandingPage  extends BasePage{
	
	JavascriptExecutor js = (JavascriptExecutor) driver;

	
	public LandingPage(WebDriver driver, Properties p) {
		super(driver, p);
		
	
	}
	
	@FindBy(xpath="//a[normalize-space()='everyone']")
	WebElement everyoneHomePage;
	@FindBy(xpath=("//a[contains(@class,'m-accept')]"))
	WebElement acceptCoockie;
	
	
	public void EveryoneHomeClick() {
	
		
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", everyoneHomePage);
		js.executeScript("arguments[0].click();", everyoneHomePage);
   
	}
	public void clickAcceptCoockie() {
		
		try {
			if (acceptCoockie.isDisplayed()) {
				acceptCoockie.click();
			}
			
		}catch(Exception e) {
			
		}
		
		
	}

}
