package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class OpdPage extends BasePage {

    public OpdPage(WebDriver driver)
    {
        super(driver);
    }

    // ---------------- LOCATORS ----------------
    @FindBy(xpath = "//span[normalize-space()='OPD']")
    WebElement btnOpd;

    // action menu items
    @FindBy(xpath = "//div[@role='menuitem'][normalize-space()='Record Vitals']")
    WebElement btnRecordVitals;

    @FindBy(xpath = "//div[@role='menuitem'][normalize-space()='Start Consultation']")
    WebElement btnStartConsultation;

    // Record Vitals dialog
    @FindBy(xpath = "//input[@id='temperature']")
    WebElement txtTemperature;

    @FindBy(xpath = "//input[@id='bpSystolic']")
    WebElement txtBpSystolic;

    @FindBy(xpath = "//input[@id='bpDiastolic']")
    WebElement txtBpDiastolic;

    @FindBy(xpath = "//button[normalize-space()='Record Vitals']")
    WebElement btnRecordVital;

    // Consultation form
    @FindBy(xpath = "//textarea[contains(@placeholder,\"What is the patient's main complaint?\")]")
    WebElement txtChiefComplaint;

    @FindBy(xpath = "//textarea[@placeholder='Physical examination findings...']")
    WebElement txtPhysicalExamination;

    @FindBy(xpath = "//textarea[@placeholder='Detailed history of the current illness...']")
    WebElement txtHistoryOfPresentIllness;

    @FindBy(xpath = "//textarea[@placeholder='Previous medical conditions...']")
    WebElement txtPastMedicalHistory;

    @FindBy(xpath = "//textarea[@placeholder='Family medical history...']")
    WebElement txtFamilyHistory;

    @FindBy(xpath = "//textarea[@placeholder='Social history and lifestyle...']")
    WebElement txtSocialHistory;

    @FindBy(xpath = "//textarea[@placeholder='Review of systems findings...']")
    WebElement txtReviewOfSystems;

    @FindBy(xpath = "//textarea[@placeholder='Enter allergies separated by commas...']")
    WebElement txtAllergies;

    @FindBy(xpath = "//textarea[@placeholder='Enter medications separated by commas...']")
    WebElement txtCurrentMedications;

    @FindBy(xpath = "//span[normalize-space()='Save as draft']")
    WebElement btnSaveAsDraft;

    // ---------------- NAVIGATION ----------------
    public void clickOpd() {
        wait.until(ExpectedConditions.elementToBeClickable(btnOpd)).click();
    }

    // Opens the action menu on the newest row for this patient with this status
    public void clickActionButton(String patientName, String status) {
        By actionBtn = By.xpath("(//tr[contains(normalize-space(),'" + patientName + "')]"
                + "[contains(normalize-space(),'" + status + "')])[1]//button[@aria-haspopup='menu']");
        clickWhenFree(actionBtn);
    }

    // ---------------- RECORD VITALS ----------------
    public void clickRecordVitals() {
        wait.until(ExpectedConditions.visibilityOf(btnRecordVitals));
        jsClick(btnRecordVitals);
    }

    public void setVitals(String temperature, String systolic, String diastolic) {
        wait.until(ExpectedConditions.visibilityOf(txtBpSystolic));
        txtTemperature.sendKeys(temperature);
        txtBpSystolic.sendKeys(systolic);
        txtBpDiastolic.sendKeys(diastolic);
    }

    public void clickRecordVital() {
        scrollAndClick(btnRecordVital);
        // wait until the dialog has closed
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath("//button[normalize-space()='Record Vitals']")));
    }

    // ---------------- START CONSULTATION ----------------
    public void clickStartConsultation() {
        wait.until(ExpectedConditions.visibilityOf(btnStartConsultation));
        jsClick(btnStartConsultation);
        wait.until(ExpectedConditions.visibilityOf(txtChiefComplaint));
    }

    public void setChiefComplaint(String v)       { txtChiefComplaint.sendKeys(v); }
    public void setPhysicalExamination(String v)  { txtPhysicalExamination.sendKeys(v); }
    public void setHistoryOfIllness(String v)     { txtHistoryOfPresentIllness.sendKeys(v); }
    public void setPastMedicalHistory(String v)   { txtPastMedicalHistory.sendKeys(v); }
    public void setFamilyHistory(String v)        { txtFamilyHistory.sendKeys(v); }
    public void setSocialHistory(String v)        { txtSocialHistory.sendKeys(v); }
    public void setReviewOfSystems(String v)      { txtReviewOfSystems.sendKeys(v); }
    public void setAllergies(String v)            { txtAllergies.sendKeys(v); }
    public void setCurrentMedications(String v)   { txtCurrentMedications.sendKeys(v); }

    public void clickSaveAsDraft() {
        scrollAndClick(btnSaveAsDraft);
    }
}