package Utility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

		public class Listnerslogic implements ITestListener {
			//Assignment 124:How can we capture screenshots for both passed
			//and failed test cases and store them in separate folders using TestNG Listeners
		@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
		TakesScreenshot ts=(TakesScreenshot) BaseTest.driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		File destination=new File("C:\\Users\\bhosa\\eclipse-workspace\\automationproject\\test-output\\Screenshot\\Pass\\pass_"+Math.random()+".png");
		try
		{
			FileHandler.copy(source, destination);
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
		TakesScreenshot ts=(TakesScreenshot) BaseTest.driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		File destination=new File("C:\\Users\\bhosa\\eclipse-workspace\\automationproject\\test-output\\Screenshot\\Fail\\fail_"+Math.random()+".png");
		try
		{
			FileHandler.copy(source, destination);
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
	}

	
}
