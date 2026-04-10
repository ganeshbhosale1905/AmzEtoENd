package project.automationproject;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
	
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	@FindBy(xpath="//*[@id='add-to-cart-button']")
	private WebElement Addtocart;
	
	@FindBy(xpath="//*[contains(@name,'proceedToRetailCheckout')]")
	private WebElement proceedtocheckout;
	
	public void addtocartbutton() throws InterruptedException
	{
		Set<String> s1=driver.getWindowHandles();
		Iterator<String> id=s1.iterator();
		String parentid=id.next();
		String childid=id.next();
		driver.switchTo().window(childid);
		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(Addtocart));
		Addtocart.click();
		
	}
	public void proceedtocheckoutbutton() throws InterruptedException
	{
		wait.until(ExpectedConditions.visibilityOf(proceedtocheckout));
		proceedtocheckout.click();
		Thread.sleep(3000);
	}
	
	public CartPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
}
