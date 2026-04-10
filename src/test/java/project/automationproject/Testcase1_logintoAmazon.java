package project.automationproject;
import org.testng.annotations.Test;

import Utility.BaseTest;

import Utility.RetryAnalyzer;

public class Testcase1_logintoAmazon extends BaseTest {
	

	@Test(retryAnalyzer=RetryAnalyzer.class)
	public void clickonsigninoption() throws InterruptedException
	{
		Homepage homepage=new Homepage(driver);
		
		homepage.hoveroveronaccountlist(driver);
		
		homepage.clicksignin();
		
		Loginpage loginpage=new Loginpage(driver);
		loginpage.enterusername();
		loginpage.continueclick();
		loginpage.enterpassword();
		loginpage.signin();
		 	
				
		
		
	}

}
