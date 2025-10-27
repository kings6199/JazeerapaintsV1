package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
	
	WebDriver driver;
	WebDriverWait wait;
	
	public BasePage(WebDriver driver) {
		
		this.driver=driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}
	
	 public void waitForVisibility(WebElement element) {
	        wait.until(ExpectedConditions.visibilityOf(element));
	    }

	    // Wait until element is clickable
	 public void waitForClickable(WebElement element) {
	        wait.until(ExpectedConditions.elementToBeClickable(element));
	    }

	    // Wait until text is present in element
	 public void waitForText(WebElement element, String text) {
	        wait.until(ExpectedConditions.textToBePresentInElement(element, text));
	    }
	 public void waitFor3Seconds() {
		    wait.withTimeout(Duration.ofSeconds(10))
		        .until(driver -> true); // lambda, always true, just waits
		}
	 public void waitForOverlayToDisappear() {
		    wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".modals-overlay")));
		}

}
