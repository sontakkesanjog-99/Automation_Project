package com.tka.Screen;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ScreenDemo {
	WebDriver driver;

	@BeforeMethod
	void setup() {
		driver = new ChromeDriver();
		driver.get("https://javabykiran.in/other/CC/login");
	}

	@Test
	void testCaptureScreenShot() throws IOException {

//		TakesScreenshot tks = (TakesScreenshot) driver;
//		File sourceFile = tks.getScreenshotAs(OutputType.FILE);
//		File targetFile = new File(
//				"C:\\Users\\hp\\Desktop\\Batch_276 pune online\\Selenium\\Automation Session\\Maven_2\\target\\LoginPage.jpg");
//		FileHandler.copy(sourceFile, targetFile);

		WebElement linkRegister = driver.findElement(By.linkText("Register"));
		File sourceFile = linkRegister.getScreenshotAs(OutputType.FILE);
		File targetFile = new File(
				"C:\\Users\\hp\\Desktop\\Batch_276 pune online\\Selenium\\Automation Session\\Maven_2\\target\\Register.jpg");
		FileHandler.copy(sourceFile, targetFile);
	}
}
