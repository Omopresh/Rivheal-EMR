package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PatientPage extends BasePage{

	public PatientPage(WebDriver driver)
	{
		super(driver);
	}
	
	
	
	
	 @FindBy(xpath = "//span[normalize-space()='Patient Management']")
	    WebElement btnPatientManagement;
	 @FindBy(xpath = "//a[@class='flex items-center gap-1.5 sm:gap-2 bg-teal-600 text-white px-2.5 sm:px-4 py-1.5 sm:py-2.5 rounded-lg hover:bg-teal-700 active:bg-teal-800 transition text-xs sm:text-sm font-medium']")
	    WebElement btnNewPatient;
	 
	// ---- Personal information ----
    @FindBy(xpath = "//input[@placeholder='Enter first name']")
    WebElement txtFirstName;

    @FindBy(xpath = "//input[@placeholder='Enter last name']")
    WebElement txtLastName;

    @FindBy(xpath = "//input[@placeholder='Enter middle name']")
    WebElement txtMiddleName;

    @FindBy(xpath = "//input[@placeholder='patient@email.com']")
    WebElement txtEmail;

    // Two phone fields share a placeholder, so use their labels
    @FindBy(xpath = "//div[9]//input[1]")
    WebElement txtPhone;

    @FindBy(xpath = "//input[@placeholder='National Identification Number']")
    WebElement txtNin;

    @FindBy(xpath = "//input[@placeholder='Enter occupation']")
    WebElement txtOccupation;

    // ---- Address ----
    @FindBy(xpath = "//input[@placeholder='Enter street address']")
    WebElement txtAddress;

    @FindBy(xpath = "//input[@placeholder='City']")
    WebElement txtCity;

    @FindBy(xpath = "//input[@placeholder='State']")
    WebElement txtState;

    // ---- Medical information ----
    @FindBy(xpath = "//input[@placeholder='e.g. Penicillin, Sulfa drugs']")
    WebElement txtAllergies;

    @FindBy(xpath = "//input[@placeholder='e.g. Diabetes Type 2, Hypertension']")
    WebElement txtCondition;

    // ---- Emergency contact (required) ----
    @FindBy(xpath = "//input[@placeholder='Full name']")
    WebElement txtEmergencyName;

    @FindBy(xpath = "//div[@class='bg-white rounded-lg sm:rounded-xl border border-gray-100 shadow-sm p-3 sm:p-4 md:p-5']//div[2]//div[1]//button[1]//*[name()='svg']")
    WebElement btnRelationshipDropdown;
    
    @FindBy(xpath = "//span[normalize-space()='Sibling']")
    WebElement btnRelationship;
    
    @FindBy(xpath = "//div[@class='md:col-span-2']//input[@placeholder='+234 800 000 0000']")
    WebElement txtEmergencyPhone;

    // ---- Insurance / HMO (optional) ----
    @FindBy(xpath = "//input[@placeholder='e.g. NHIS, Hygeia, AXA Mansard']")
    WebElement txtHmoProvider;

    @FindBy(xpath = "//input[@placeholder='HMO membership number']")
    WebElement txtHmoId;

    @FindBy(xpath = "//div[3]//div[1]//button[1]//*[name()='svg']")
    WebElement btnPlanDropdown;

    @FindBy(xpath = "//body//div//button[3]")
    WebElement btnPlanType;

    @FindBy(xpath = "//input[@placeholder='Policy number']")
    WebElement txtPolicyNumber;

    // ---- Button ----
    @FindBy(xpath = "//button[contains(normalize-space(),'Register Patient')]")
    WebElement btnRegisterPatient;
    
    
    public void clickPatientManagement() {
        wait.until(ExpectedConditions.elementToBeClickable(btnPatientManagement)).click();
    }

    public void clickNewPatient() {
        wait.until(ExpectedConditions.elementToBeClickable(btnNewPatient)).click();
        wait.until(ExpectedConditions.visibilityOf(txtFirstName));
    }

    public void setFirstName(String v)   { txtFirstName.sendKeys(v); }
    public void setLastName(String v)    { txtLastName.sendKeys(v); }
    public void setMiddleName(String v)  { txtMiddleName.sendKeys(v); }
    public void setEmail(String v)       { txtEmail.sendKeys(v); }
    public void setPhone(String v)       { txtPhone.sendKeys(v); }
    public void setNin(String v)         { txtNin.sendKeys(v); }
    public void setOccupation(String v)  { txtOccupation.sendKeys(v); }

    public void setDob(String day, String month, String year) {
        pick("Date of Birth", 1, day);
        pick("Date of Birth", 2, month);
        pick("Date of Birth", 3, year);
    }

    public void setGender(String v)        { pick("Gender", 1, v); }
    public void setBloodType(String v)     { pick("Blood Type", 1, v); }
    public void setGenotype(String v)      { pick("Genotype", 1, v); }
    public void setMaritalStatus(String v) { pick("Marital Status", 1, v); }
    public void setRelationship(String v)  { pick("Relationship", 1, v); }
    public void setPlanType(String v)      { pick("Insurance Plan Type", 1, v); }

    public void setInsuranceExpiry(String d, String m, String y) {
        pick("Insurance Expiry", 1, d);
        pick("Insurance Expiry", 2, m);
        pick("Insurance Expiry", 3, y);
    }

    public void setAddress(String street, String city, String state) {
        txtAddress.sendKeys(street);
        txtCity.sendKeys(city);
        txtState.sendKeys(state);
    }

    public void setMedicalInfo(String allergies, String conditions) {
        txtAllergies.sendKeys(allergies);
        txtCondition.sendKeys(conditions);
    }

    public void setEmergencyContact(String name, String phone) {
        txtEmergencyName.sendKeys(name);
        btnRelationshipDropdown.click();
        btnRelationship.click();
        txtEmergencyPhone.sendKeys(phone);
    }

    public void setInsurance(String provider, String memberId, String policyNo) {
        txtHmoProvider.sendKeys(provider);
        txtHmoId.sendKeys(memberId);
        btnPlanDropdown.click();
        btnPlanType.click();
        txtPolicyNumber.sendKeys(policyNo);
    }

    public void clickRegister() {
        scrollAndClick(btnRegisterPatient);
    }

}