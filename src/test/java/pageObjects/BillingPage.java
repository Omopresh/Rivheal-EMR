package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BillingPage extends BasePage {

    public BillingPage(WebDriver driver)
    {
        super(driver);
    }

    // ---------------- LOCATORS ----------------
    @FindBy(xpath = "//span[normalize-space()='Billing']")
    WebElement btnBilling;

    @FindBy(xpath = "//div[normalize-space()='Pay']")
    WebElement btnPay;

    @FindBy(xpath = "//div[@class='p-6 space-y-4']//div//button[@type='button']")
    WebElement btnPaymentDropdown;

    @FindBy(xpath = "//button[normalize-space()='Record Payment']")
    WebElement btnRecordPayment;

    // ---------------- ACTIONS ----------------
    public void clickBilling() {
        wait.until(ExpectedConditions.elementToBeClickable(btnBilling)).click();
    }

    // Billing lists the newest invoice first, so [1] is the newest row for this patient
    public void clickActionButton(String patientName) {
        By actionBtn = By.xpath("(//tr[contains(normalize-space(),'" + patientName + "')])[1]//button[@aria-haspopup='menu']");
        clickWhenFree(actionBtn);
    }
    public void clickPay() {
        wait.until(ExpectedConditions.visibilityOf(btnPay));
        jsClick(btnPay);
    }

    public void selectPaymentMethod(String method) {
        wait.until(ExpectedConditions.elementToBeClickable(btnPaymentDropdown)).click();
        By option = By.xpath("//div[@role='dialog']//span[@class='truncate'][normalize-space()='" + method + "']");
        scrollAndClick(wait.until(ExpectedConditions.visibilityOfElementLocated(option)));
    }

    public void clickRecordPayment() {
        scrollAndClick(btnRecordPayment);
    }
}