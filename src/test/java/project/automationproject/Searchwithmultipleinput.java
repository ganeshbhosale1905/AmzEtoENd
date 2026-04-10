package project.automationproject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class Searchwithmultipleinput {

	
		// Assignment 123: How can you run the same test case with multiple inputs
		
		@Test(dataProvider="searchdata")
		public void youtubesearch(String product)
		{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.youtube.com/");
		driver.findElement(By.xpath("//input[@name='search_query']")).sendKeys(product+Keys.ENTER);
		}
		
		@DataProvider(name = "searchdata")
		public Object searchdata()
		{
			Object[][] d1=new Object[3][1];
			d1[0][0]="shoes";
			d1[1][0]="table";
			d1[2][0]="mobile";
			
			return d1;
		}

	}


