package project.automationproject;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Utility.BaseTest;
import Utility.Listnerslogic;
@Listeners(Listnerslogic.class)
public class Loggoutpage extends BaseTest {
	//Assignment 126: Login to Amazon->Verify it using Assertion if my test case is Pass
	//Login to Amazon->logout->Verify it using Assertion if my test case is Pass
	//Login to Amazon->search the product ->Verify it using Assertion if my test case is Pass

	@Test(priority=3)
	public void logout() throws InterruptedException
	{
		Actions a=new Actions(driver);
		a.moveToElement(driver.findElement(By.xpath("//*[@class='nav-line-2 ']"))).build().perform();
		Thread.sleep(8000);
		driver.findElement(By.xpath("//*[text()='Sign Out']")).click();
		//String title=driver.getTitle();
		//Assert.assertEquals(title, "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.");
		boolean isdisplayed=driver.findElement(By.xpath("//*[contains(text(),'Sign in or create account')]")).isDisplayed();
		Assert.assertTrue(isdisplayed);
		
		
		
	}

}
