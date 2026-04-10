package project.automationproject;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGAnnotation {

//Assignment 120:WAP using below annotaations in TestNG
//@BeforeSuite @BeforeTest @BeforeClass @BeforeMethod @Test
//@AfterMethod @AfterClass @AfterTest @AfterSuite
		@BeforeSuite
		public void beforesuite()
		{
			System.out.println("Beforesuite executed");
		}
		@BeforeClass
		public void beforeClass()
		{
			System.out.println("BeforeClass executed");
		}
		@BeforeMethod
		public void beforeemethod()
		{
			System.out.println("Beforemethod executed");
		}
		@BeforeTest
		public void beforeTest()
		{
			
			System.out.println("BeforeTest executed");
		}
		
		@Test
		public void test()
		{
			System.out.println("Test executed");
		}
		
		@AfterTest
		public void aftertest()
		{
			System.out.println("AfterTest executed");
		}
		@AfterMethod
		public void aftermethod()
		{
			System.out.println("Aftermethod executed");
		}
		@AfterClass
		public void afterclass()
		{
			System.out.println("Afterclass executed");
		}
		
		@AfterSuite
		public void aftersuite()
		{
			System.out.println("Aftersuite executed");
		}
		

	}


