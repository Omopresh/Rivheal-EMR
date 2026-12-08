package testCases;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC001_LoginTest extends BaseClass{

	@Test(groups={"Regression","Master","Sanity"})
	public void verify_login() throws InterruptedException
	{
		
		logger.info("**** Starting TC001_LoginTest ****");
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
	    logger.info("**** Finishing  TC001_LoginTest ****");
	}
	
	
	
	
	
	
	
	
	
	
}
