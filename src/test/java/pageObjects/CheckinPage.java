package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckinPage extends BasePage {

    public CheckinPage(WebDriver driver)
    {
        super(driver);
    }

    // ---------------- LOCATORS ----------------
    @FindBy(xpath = "//span[normalize-space()='Appointments']")
    WebElement btnAppointment;

    @FindBy(xpath = "//div[@role='menuitem'][normalize-space()='View Appointment']")
    WebElement btnViewAppointment;

    @FindBy(xpath = "//button[normalize-space()='Check In']")
    WebElement btnCheckIn;

    // the confirm button inside the Check In dialog
    @FindBy(xpath = "//div[@role='dialog' or contains(@class,'fixed')]//button[contains(normalize-space(),'Check')]")
    WebElement btnCheckinPopup;

    @FindBy(xpath = "//button[@title='navigate to appoint']")
    WebElement btnBackButton;

    // ---------------- ACTIONS ----------------
    public void clickAppointment() {
        wait.until(ExpectedConditions.elementToBeClickable(btnAppointment)).click();
    }


 public void clickActionButton(String patientName) {
     By actionBtn = By.xpath("(//tr[contains(normalize-space(),'" + patientName + "')]"
             + "[contains(normalize-space(),'Paid')]"
             + "[contains(normalize-space(),'Scheduled')])[last()]"
             + "//button[@aria-haspopup='menu']");
     clickWhenFree(actionBtn);
 }

    public void clickViewAppointment() {
        wait.until(ExpectedConditions.visibilityOf(btnViewAppointment));
        jsClick(btnViewAppointment);
    }

    public void clickCheckIn() {
        wait.until(ExpectedConditions.elementToBeClickable(btnCheckIn)).click();
    }

    public void clickCheckinPopup() {
        wait.until(ExpectedConditions.elementToBeClickable(btnCheckinPopup)).click();
    }

    public void clickBackButton() {
        wait.until(ExpectedConditions.elementToBeClickable(btnBackButton)).click();
    }

    public boolean isCheckedIn() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[normalize-space()='Checked In']")));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}