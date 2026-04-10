package project.automationproject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homepage {
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	public Homepage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this); 
    }
	
	@FindBy(xpath="//*[@class='nav-line-2 ']")
	private WebElement AccountandList;
	
	@FindBy(xpath="//*[text()='Sign in']")
	private WebElement signin;
	
	public void hoveroveronaccountlist(WebDriver driver)
	{
		wait.until(ExpectedConditions.visibilityOf(AccountandList));
		Actions a=new Actions(driver);
		a.moveToElement(AccountandList).build().perform();
		
	}
	public void clicksignin()
	{
		wait.until(ExpectedConditions.visibilityOf(signin));
		signin.click();
	}
	

}
