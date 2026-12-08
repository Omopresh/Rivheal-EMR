package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LabTestPage extends BasePage {

    public LabTestPage(WebDriver driver)
    {
        super(driver);
    }

    // ---------------- LOCATORS ----------------
    @FindBy(xpath = "//button[normalize-space()='Lab']")
    WebElement btnLab;

    // the dropdown under the "Test" label in the Laboratory Request dialog
    @FindBy(xpath = "//label[normalize-space()='Test']/following::button[1]")
    WebElement btnTestDropdown;

    @FindBy(xpath = "//input[@placeholder='Search...']")
    WebElement txtSearch;

    @FindBy(xpath = "//textarea[@placeholder='Any notes for this test...']")
    WebElement txtNote;

    @FindBy(xpath = "//button[normalize-space()='Create Lab Request']")
    WebElement btnCreateLab;

    // ---------------- ACTIONS ----------------
    public void clickLab() {
        scrollAndClick(btnLab);
        wait.until(ExpectedConditions.visibilityOf(btnTestDropdown));
    }

    // Opens the Test dropdown, searches, and clicks the option with this text
    public void selectTest(String testName) {
        wait.until(ExpectedConditions.elementToBeClickable(btnTestDropdown)).click();
        wait.until(ExpectedConditions.visibilityOf(txtSearch)).sendKeys(testName);
        By option = By.xpath("//div[@role='dialog']//span[@class='truncate'][contains(normalize-space(),'" + testName + "')]");
        scrollAndClick(wait.until(ExpectedConditions.visibilityOfElementLocated(option)));
    }

    public void setNote(String v) {
        txtNote.sendKeys(v);
    }

    public void clickCreateLabRequest() {
        scrollAndClick(btnCreateLab);
    }
}