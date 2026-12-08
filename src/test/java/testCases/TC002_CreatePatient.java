package testCases;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import pageObjects.PatientPage;
import testBase.BaseClass;

public class TC002_CreatePatient extends BaseClass{

	
	@Test(groups={"Regression","Master","Sanity"})
	public void verify_login() throws InterruptedException
	{
		logger.info("Starting TC002_CreatePatientTest ****");
		LoginPage lp = new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clickSignIn();
		lp.enterOtpManually();
		lp.clickVerify();


		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
		Assert.assertFalse(driver.getCurrentUrl().contains("/login"), "Login failed");

		lp.selectMainBranch();
		Thread.sleep(10000);
		wait.until(ExpectedConditions.urlContains("/dashboard"));

		PatientPage pp = new PatientPage(driver);
		pp.clickPatientManagement();
		pp.clickNewPatient();

		// Personal information
		pp.setFirstName(randomString().toUpperCase());
		pp.setLastName(randomString().toUpperCase());
		pp.setMiddleName(randomString().toUpperCase());
		pp.setEmail(randomString() + "@yopmail.com");
		pp.setDob("15", "March", "1990");
		pp.setGender("Male");
		pp.setBloodType("O+");
		pp.setGenotype("AA");
		pp.setPhone(randomPhone());
		pp.setNin(randomNumber());
		pp.setMaritalStatus("Single");
		pp.setOccupation("Engineer");

		// Address
		pp.setAddress("12 Test Street", "Abuja", "FCT");

		// Medical information
		pp.setMedicalInfo("Penicillin", "Hypertension");

		// Emergency contact
		pp.setEmergencyContact("Jane Doe", randomNumber());

		// Insurance / HMO
		pp.setInsurance("NHIS", "HMO" + randomNumber(), "POL" + randomPhone());
		pp.setInsuranceExpiry("03", "May", "2028");

		pp.clickRegister();

		wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/patients/new")));
		Assert.assertFalse(driver.getCurrentUrl().contains("/patients/new"),
				"Patient was not registered: still on the registration form");
		logger.info("**** Finishing TC002_CreatepatientTest ****");
	}
	
		
}
