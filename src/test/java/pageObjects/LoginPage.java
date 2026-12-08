package pageObjects;

import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage  extends BasePage{
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}

	
	
	@FindBy(xpath="//input[@placeholder='you@hospital.com']")
	WebElement txtEmailAddress;
	
	@FindBy(xpath="//input[@placeholder='••••••••']")
	WebElement txtPassword;
	
	@FindBy(xpath="//button[normalize-space()='Sign In']")
	WebElement btnSignIn;
	
	@FindBy(xpath="//input[@id='device-code']")
	WebElement txtOtpInput;
	
	@FindBy(xpath="//button[normalize-space()='Verify and sign in']")
	WebElement btnVerify;
	
	@FindBy(xpath = "//button[.//p[normalize-space()='JWH-LG-123-MAIN']]")
	WebElement mainBranch;
	
	
	
	public void setEmail(String email) 
	{
	    txtEmailAddress.sendKeys(email);
	}
	
	
	public void setPassword(String pwd)
	{
		txtPassword.sendKeys(pwd);
	}
	
	
	public void clickSignIn()
	{
		btnSignIn.click();
	}
	
	public void enterOtpManually() 
	{
	    System.out.print("Enter OTP manually: ");
	    Scanner scanner = new Scanner(System.in);
	    String otp = scanner.nextLine().trim();

	    if (!otp.matches("\\d{6}")) {
	        throw new IllegalArgumentException("OTP must be exactly 6 digits");
	    }

	    txtOtpInput.sendKeys(otp);
	}

	public void clickVerify()
	{
	    btnVerify.click();
	}
	
	public void selectMainBranch() 
	{
	    wait.until(ExpectedConditions.elementToBeClickable(mainBranch)).click();
    }    
	
}
