package testCases;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AppointmentPage;
import pageObjects.BillingPage;
import pageObjects.CheckinPage;
import pageObjects.LabTestPage;
import pageObjects.LoginPage;
import pageObjects.OpdPage;
import testBase.BaseClass;

public class TC00_LabTest extends BaseClass{

	@Test()
	public void verify_labtest() throws InterruptedException 
	{
		logger.info("Starting TC007_LabTest ****");
		// ---------- Login ----------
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
		cp.clickActionButton("");
		cp.clickViewAppointment();
		cp.clickCheckIn();
		cp.clickCheckinPopup();
		Assert.assertTrue(cp.isCheckedIn(), "Check-in failed");
		cp.clickBackButton(); 
		
		// ---5. Opd ----
		
		OpdPage op = new OpdPage(driver);
		

		// record vitals
		op.clickOpd();
		op.clickActionButton("Oyindamola", "checked in");
		op.clickRecordVitals();
		op.setVitals("37.5", "120", "80");
		op.clickRecordVital();

		// start consultation
		op.clickActionButton("Oyindamola", "checked in");
		op.clickStartConsultation();

		op.setChiefComplaint(p.getProperty("chiefComplaint"));
		op.setPhysicalExamination(p.getProperty("physicalExamination"));
		op.setHistoryOfIllness(p.getProperty("historyOfIllness"));
		op.setPastMedicalHistory(p.getProperty("pastMedicalHistory"));
		op.setFamilyHistory(p.getProperty("familyHistory"));
		op.setSocialHistory(p.getProperty("socialHistory"));
		op.setReviewOfSystems(p.getProperty("reviewOfSystems"));
		op.setAllergies(p.getProperty("allergies"));
		op.setCurrentMedications(p.getProperty("currentMedications"));
		op.clickSaveAsDraft();
		
		LabTestPage lt = new LabTestPage(driver);
		lt.clickLab();
		lt.selectTest(p.getProperty("labTest"));
		lt.setNote(p.getProperty("labNote"));
		lt.clickCreateLabRequest();
		
		logger.info("Finishing TC007_LabTest ****");
	}
	

}
