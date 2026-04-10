package project.automationproject;


import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Utility.BaseTest;

import Utility.RetryAnalyzer;

public class Testcase3_AddtocartoAmazon extends BaseTest {
	

	@Test(retryAnalyzer=RetryAnalyzer.class)
	public void productaddtocart() throws InterruptedException
	{
		CartPage c=new CartPage(driver);
		c.addtocartbutton();
		c.proceedtocheckoutbutton();
		
		
		
	}

}
