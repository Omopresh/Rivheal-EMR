package testCases;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AppointmentPage;
import pageObjects.BillingPage;
import pageObjects.CheckinPage;
import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC005_Checkin extends BaseClass {

	@Test(description = "Book an appointment, generate the invoice and pay it in Billing and checkin")
	public void verify_check_in() throws InterruptedException {
		
		logger.info("Starting TC005_CheckinTest ****");
		
		// ---------- Login ----------
		LoginPage lp = new LoginPage(driver);
		lp.setEmail("preciousomonosi@gmail.com");
		lp.setPassword("Lead@123");
		lp.clickSignIn();
		lp.enterOtpManually();
		lp.clickVerify();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
		Assert.assertFalse(driver.getCurrentUrl().contains("/login"), "Login failed");

		lp.selectMainBranch();
		Thread.sleep(10000);
		wait.until(ExpectedConditions.urlContains("/dashboard"));

		// ---------- 1. Book appointment ----------
		AppointmentPage ap = new AppointmentPage(driver);
		ap.clickAppointments();
		ap.clickNewAppointment();

		ap.setPatient(p.getProperty("patientName"));
		ap.setDepartment(p.getProperty("department"));
		ap.setDoctor(p.getProperty("doctor"));
		ap.setType(p.getProperty("appointmentType"));

		ap.setReason(p.getProperty("appointmentReason"));
		ap.setSymptoms(p.getProperty("symptoms"));
		ap.setNotes(p.getProperty("appointmentNotes"));
		ap.setDuration(p.getProperty("duration"));
		ap.clickBook();

		Assert.assertTrue(ap.isAppointmentBooked(), "Appointment was not booked");

		// ---------- 2. Generate invoice ----------
		ap.clickActionButton(p.getProperty("patientName"));
		ap.clickViewAppointment();
		ap.clickGenerateInvoice1();
		ap.clickGenerateInvoice2();
		ap.clickBackButton();

		// ---------- 3. Billing: pay the invoice ----------
		BillingPage bp = new BillingPage(driver);
		bp.clickBilling();
		bp.clickActionButton(p.getProperty("patientName"));
		bp.clickPay();
		bp.selectPaymentMethod(p.getProperty("paymentMethod"));
		bp.clickRecordPayment();
		
		CheckinPage cp = new CheckinPage(driver);
		cp.clickAppointment();
		cp.clickActionButton(p.getProperty("patientName"));
		cp.clickViewAppointment();
		cp.clickCheckIn();
		cp.clickCheckinPopup();
		Assert.assertTrue(cp.isCheckedIn(), "Check-in failed");
		cp.clickBackButton(); 
		logger.info("Finishing TC005_BookappointmentTest ****");
		

		
		
		
		
	}
}