package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AppointmentPage extends BasePage {

    public AppointmentPage(WebDriver driver)
    {
        super(driver);
    }

    // ---------------- LOCATORS ----------------
    @FindBy(xpath = "//span[normalize-space()='Appointments']")
    WebElement btnAppointments;

    @FindBy(xpath = "//a[normalize-space()='New Appointment']")
    WebElement btnNewAppointment;

    // the buttons that OPEN each dropdown
    @FindBy(xpath = "//div[@class='md:col-span-2']//button[@type='button']//*[name()='svg']")
    WebElement btnPatientDropdown;

    @FindBy(xpath = "//div[@class='bg-white rounded-xl border border-gray-100 shadow-sm p-5 space-y-5']//div[2]//div[1]//button[1]//*[name()='svg']")
    WebElement btnDepartmentDropdown;

    @FindBy(xpath = "//label[contains(normalize-space(),'Doctor')]/following::*[self::button or self::input][1]")
    WebElement btnDoctorDropdown;

    @FindBy(xpath = "//div[@class='grid grid-cols-2 gap-4']//div//button[@type='button']")
    WebElement btnTypeDropdown;

    // the search box inside the Patient dropdown
    @FindBy(xpath = "//input[@placeholder='Search...']")
    WebElement txtSearch;

    // text fields
    @FindBy(xpath = "//textarea[@placeholder='Brief reason for appointment']")
    WebElement txtReason;

    @FindBy(xpath = "//textarea[@placeholder='e.g. Fever, Cough, Headache']")
    WebElement txtSymptoms;

    @FindBy(xpath = "//textarea[@placeholder='Any additional notes...']")
    WebElement txtNotes;

    @FindBy(xpath = "//input[@placeholder='15, 30, 45, 60']")
    WebElement txtDuration;

    @FindBy(xpath = "//button[contains(normalize-space(),'Book Appointment')]")
    WebElement btnBookAppointment;
    
   
    
    @FindBy(xpath = "//div[normalize-space()='View Appointment']")
    WebElement btnViewAppointment;
    
    @FindBy(xpath = "//button[normalize-space()='Generate invoice']")
    WebElement btnGenerateInvoice1;
    
    @FindBy(xpath = "//button[@class='w-full px-4 py-2.5 text-sm bg-teal-600 text-white rounded-lg hover:bg-teal-700 disabled:opacity-60 flex items-center justify-center gap-2']")
    WebElement btnGnerateInvoice2;
    
    @FindBy(xpath = "//button[@title='navigate to appoint']//*[name()='svg']")
    WebElement btnBackButton;
    
    
    
    // ---------------- NAVIGATION ----------------
    public void clickAppointments() {
        wait.until(ExpectedConditions.elementToBeClickable(btnAppointments)).click();
    }

    public void clickNewAppointment() {
        wait.until(ExpectedConditions.elementToBeClickable(btnNewAppointment)).click();
    }

    // ---------------- THE ONE METHOD THAT CLICKS AN OPTION ----------------
    // Finds the option with this text inside the open popup, then clicks it
    public void selectOption(String text) {
        By option = By.xpath("//div[@role='dialog']//span[@class='truncate'][contains(normalize-space(),'" + text + "')]");
        scrollAndClick(wait.until(ExpectedConditions.visibilityOfElementLocated(option)));
    }

    // ---------------- DROPDOWNS ----------------
    private void open(WebElement dropdown) {
        wait.until(ExpectedConditions.elementToBeClickable(dropdown)).click();
    }

    public void setPatient(String name) {
        open(btnPatientDropdown);
        wait.until(ExpectedConditions.visibilityOf(txtSearch)).sendKeys(name);
        selectOption(name);
    }

    public void setDepartment(String v) { open(btnDepartmentDropdown); selectOption(v); }
    public void setDoctor(String v)     { open(btnDoctorDropdown);     selectOption(v); }
    public void setType(String v)       { open(btnTypeDropdown);       selectOption(v); }

    // ---------------- TEXT FIELDS ----------------
    public void setReason(String v)   { txtReason.sendKeys(v); }
    public void setSymptoms(String v) { txtSymptoms.sendKeys(v); }
    public void setNotes(String v)    { txtNotes.sendKeys(v); }
    public void setDuration(String v) { txtDuration.sendKeys(v); }

    // ---------------- BOOK ----------------
    public void clickBook() {
        scrollAndClick(btnBookAppointment);
    }

    public boolean isAppointmentBooked() {
        try {
            wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/appointments/new")));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
        
    }
    
    public void clickActionButton(String patientName) {
        By actionBtn = By.xpath("(//tr[contains(normalize-space(),'" + patientName + "')])[last()]//button[@aria-haspopup='menu']");
        wait.until(ExpectedConditions.elementToBeClickable(actionBtn)).click();
    }
    
    
    public void clickViewAppointment()
    {
        wait.until(ExpectedConditions.visibilityOf(btnViewAppointment));
        jsClick(btnViewAppointment);
    }
    
    public void clickGenerateInvoice1() 
    {
        wait.until(ExpectedConditions.elementToBeClickable(btnGenerateInvoice1)).click();
    }
    
    public void clickGenerateInvoice2() 
    {
        wait.until(ExpectedConditions.elementToBeClickable(btnGnerateInvoice2)).click();
    }
    
    public void clickBackButton() 
    {
        wait.until(ExpectedConditions.elementToBeClickable(btnBackButton)).click();
    }
    
}
    
    
    
