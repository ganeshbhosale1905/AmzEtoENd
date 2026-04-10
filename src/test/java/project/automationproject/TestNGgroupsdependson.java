package project.automationproject;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNGgroupsdependson {
	//Assignment 127: WAP on TestNG 	-groups	-dependsOnMethods	-timeOut parameter	How to skip any test case?
	
	@Test(groups="smoke")
	public void homepage()
	{
		
		Assert.assertTrue(false);
	}
	@Test(groups="smoke",enabled=false)
	public void Registrationpage()
	{
		System.out.println("User on Registration page");
	}
	@Test(groups="smoke",dependsOnMethods="homepage")
	public void loginpage()
	{
		System.out.println("User on login page");
	}
	@Test(groups="smoke",timeOut=2000)
	public void logoutpage() throws InterruptedException
	{
		Thread.sleep(3000);
		System.out.println("User on logout page");
	}
	
	

}
