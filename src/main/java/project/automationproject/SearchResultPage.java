package project.automationproject;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchResultPage {
	
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	@FindBy(id="twotabsearchtextbox")
	private WebElement searchtextbox ;
	
	@FindBy(xpath="//*[contains(@aria-label ,'Men THUNDER')]")
	private WebElement searchresult ;
	
	public void searchproduct()
	{
		wait.until(ExpectedConditions.elementToBeClickable(searchtextbox));
		searchtextbox.sendKeys("shoes"+Keys.ENTER);
	}
	public void shoessearchresults()
	{
		wait.until(ExpectedConditions.visibilityOf(searchresult));
		searchresult.click();
	}
	public SearchResultPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
}
