package project.automationproject;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PaymentPage {
	
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	@FindBy(xpath="//*[contains(text(),'Credit or debit card')]")
	private WebElement creditcard;
	
	@FindBy(linkText="Add a new credit or debit card")
	private WebElement addcreditordebitcard;
	
	@FindBy(xpath="//*[@name='ApxSecureIframe']")
	private WebElement frameid;
	
	@FindBy(name="addCreditCardNumber")
	private WebElement creditcardnumber;
	
	@FindBy(xpath="//input[contains(@name,'AddCreditCardEvent')]")
	private WebElement Continue;
	
	public void paymentdetail() throws InterruptedException
	{
		
		//JavascriptExecutor js = (JavascriptExecutor) driver;
		//js.executeScript("arguments[0].scrollIntoView(true);", "creditCard");
		wait.until(ExpectedConditions.visibilityOf(creditcard));
		creditcard.click();
		wait.until(ExpectedConditions.visibilityOf(addcreditordebitcard));
		addcreditordebitcard.click();
		
		driver.switchTo().frame(frameid);
		wait.until(ExpectedConditions.visibilityOf(creditcardnumber));
		creditcardnumber.sendKeys("16161616161616");
		wait.until(ExpectedConditions.elementToBeClickable(Continue));
		Continue.click();
		
		
	}
		
	public PaymentPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
}
