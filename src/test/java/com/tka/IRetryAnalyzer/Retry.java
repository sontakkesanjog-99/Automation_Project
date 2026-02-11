package com.tka.IRetryAnalyzer;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer {
	int intialcount = 0;
	int maxcount = 5;

	@Override
	public boolean retry(ITestResult result) {
		if (intialcount < maxcount) {
			intialcount++;
			return true;
		}

		return false;
	}

}
