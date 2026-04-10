package Utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterTest;

import org.testng.annotations.BeforeTest;

public class BaseTest {

	
public static WebDriver driver;
		@BeforeTest
		public void Launchbrowser()
		{
			driver=new ChromeDriver();
			driver.get("https://www.amazon.in/");
			driver.manage().window().maximize();
			Reporter.log("Amazon launched sussesfully");
					
		}
		@AfterTest
		public void quitBrowser()
		{
		driver.quit();
		}



	}


