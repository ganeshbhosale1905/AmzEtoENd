package project.automationproject;

import org.testng.annotations.Test;

public class Testngfeatureannotation {

	//Assignment 119:WAP using below in TestNG
	//	1)priority 	2)invocationCount 	3)timeout 	4)enabled
		@Test(enabled=false)
		public void login()
		{
			System.out.println("Test case Execute for login method");
		}
		@Test(priority=1)
		public void registration()
		{
			System.out.println("Test case Execute for registration method");
		}
		@Test(invocationCount=2,timeOut=100)
		public void Homepage()
		{
			System.out.println("Test case Execute for Homepage method");
		}
		
		
	}


