package testCases;

import java.time.Duration;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AppointmentPage;
import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC0003_BookAppointment extends BaseClass {


		@Test(description = "Verify an appointment can be booked")
		public void verify_book_appointment() throws InterruptedException, TimeoutException {

			// Login
			
			logger.info("Starting TC003_BookappointmentTest ****");
			try
			{
			
				LoginPage lp = new LoginPage(driver);
				lp.setEmail(p.getProperty("email"));
				lp.setPassword(p.getProperty("password"));
				lp.clickSignIn();
				lp.enterOtpManually();
				lp.clickVerify();

			logger.info("Login Details");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
			Assert.assertFalse(driver.getCurrentUrl().contains("/login"), "Login failed");

			lp.selectMainBranch();
			Thread.sleep(10000);
			wait.until(ExpectedConditions.urlContains("/dashboard"));

			// Book appointment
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
			logger.info("Validating AppointmentisBooked");
			Assert.assertTrue(ap.isAppointmentBooked(), "Appointment was not booked");
			
			
			ap.clickActionButton(p.getProperty("patientName"));
			ap.clickViewAppointment();
			ap.clickGenerateInvoice1();
			ap.clickGenerateInvoice2();
			ap.clickBackButton();
			}
			catch(Exception e)
			{
				logger.error("Test failed...");
				logger.debug("Debug logs..");
				Assert.fail();
			}
			 logger.info("*** Finished BookingAppointmentTest ***");
		}
		  
		
		}
		