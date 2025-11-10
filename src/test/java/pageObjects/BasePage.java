package pageObjects;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
	
	WebDriver driver;
	WebDriverWait wait;
	public Properties p;
	public String language;
	
	
	public BasePage(WebDriver driver, Properties p) {
		
		this.driver=driver;
		this.p = p;
		 this.language = p.getProperty("language"); // ✅ store language globally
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
	 public void waitFor5Seconds() {
		    wait.withTimeout(Duration.ofSeconds(5))
		        .until(driver -> true); // lambda, always true, just waits
		}
	 public void waitForOverlayToDisappear() {
		    wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".modals-overlay")));
		}
	 public void waitFixedDuration(int seconds) {
		    try {
		        new WebDriverWait(driver, Duration.ofSeconds(seconds))
		            .until(d -> false); // wait until timeout expires
		    } catch (Exception ignored) {
		        // swallow timeout exception — we only wanted the pause
		    }
		}
	 
	 public void scrollIntoView(WebElement element) {
		    ((org.openqa.selenium.JavascriptExecutor) driver)
		            .executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'smooth'});", element);
		}
	 
	 public WebElement selectLangElement(WebElement english, WebElement arabic) {
	        return language.equalsIgnoreCase("ar") ? arabic : english;
	    }
	 


	
	}
	
	
	
	
	
	
	