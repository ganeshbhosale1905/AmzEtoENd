package Utility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer{
		//Assignment 122:How to retry the failed test cases in TestNG
		int count=0;
		int maxretry=2;
		

	@Override
	public boolean retry(ITestResult result) {
		if(count<maxretry)
		{
			count++;
			return true;
		}
		return false;
	}

}
