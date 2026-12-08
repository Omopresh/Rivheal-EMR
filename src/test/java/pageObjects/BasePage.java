package pageObjects;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

	
	WebDriver driver;
	protected WebDriverWait wait;
	
	public BasePage(WebDriver driver)
	{
		 
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	        PageFactory.initElements(driver, this);
	}
	
	//Using JavaScript Executor
	public void clickUsingJS(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }
	
	
	// Scroll to an element, then click it
    protected void scrollAndClick(WebElement element) 
    {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    // Open a dropdown under a label and choose an option by its text
    protected void pick(String label, int n, String option) {
        By dropdown = By.xpath("(//label[contains(normalize-space(),'" + label + "')]"
                + "/following::button[@aria-haspopup='dialog'])[" + n + "]");
        wait.until(ExpectedConditions.elementToBeClickable(dropdown)).click();

        By opt = By.xpath("//*[@role='dialog']//button[normalize-space()='" + option + "']"
                + " | //*[@role='option'][normalize-space()='" + option + "']");
        WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(opt));
        scrollAndClick(el);
    }
	
	
    protected void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }
	
	
    // Keeps trying a normal click until nothing is covering the element (e.g. a toast)
    protected void clickWhenFree(By locator) {
        wait.until(d -> {
            try {
                d.findElement(locator).click();
                return true;
            } catch (ElementClickInterceptedException | NoSuchElementException | StaleElementReferenceException e) {
                return false;
            }
        });
    }
	
	
	
	
	
}
