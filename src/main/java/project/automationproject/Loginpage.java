package project.automationproject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loginpage {
	
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	@FindBy(id="ap_email_login")
	private WebElement username;
	
	@FindBy(xpath="//*[contains(@id,'continue')]")
	private WebElement continuebutton;
	
	@FindBy(name="password")
	private WebElement password;
	
	@FindBy(id="auth-signin-button")
	private WebElement signinbutton;
	
	public void enterusername()
	{
		wait.until(ExpectedConditions.elementToBeClickable(username));
		username.sendKeys("bhosaleganesh572@gmail.com");
	}
	public void continueclick()
	{
		wait.until(ExpectedConditions.visibilityOf(continuebutton));
		continuebutton.click();
	}
	public void enterpassword()
	{
		wait.until(ExpectedConditions.elementToBeClickable(password));
		password.sendKeys("Surekha@123");
	}
	public void signin()
	{
		wait.until(ExpectedConditions.visibilityOf(signinbutton));
		signinbutton.click();
	}
	public Loginpage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		
	}

}
