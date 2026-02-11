package com.tka.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Validation_2 {
	@Test
	public void testvalidInput() {
		
		// Open Browser
		ChromeDriver driver = new ChromeDriver();
		
		// Open URl
		driver.get("https://practicetestautomation.com/practice-test-login/");
		
		// Enter valid Username in username filed
		WebElement txtUsername = driver.findElement(By.id("username"));
		txtUsername.sendKeys("student");
		
		// Enter valid Password in Password filed
		WebElement txtPassword = driver.findElement(By.name("password"));
		txtPassword.sendKeys("Password123");
		
		// Click on Submit button
		WebElement btnSumbit = driver.findElement(By.id("submit"));
		btnSumbit.click();
		
		// Test actualTitle with exceptedTitle
		String actualTital = driver.getTitle();
		String exceptedTitle = "Login Sucess";
		Assert.assertEquals(actualTital, exceptedTitle, "Title mismatch");
	
		// Closes only the current browser window
		driver.close();

	}

	@Test
	public void testvalidUrl() {
		
		// Open Browser
		ChromeDriver driver = new ChromeDriver();
		
		// Open URL
		driver.get("https://practicetestautomation.com/practice-test-login/");
		
		// Enter valid Username in Username filed
		WebElement txtUsername = driver.findElement(By.id("username"));
		txtUsername.sendKeys("student");
		
		// Enter valid Password in Password filed
		WebElement txtPassword = driver.findElement(By.name("password"));
		txtPassword.sendKeys("Password123");
		
		// Click on Submit button
		WebElement btnSubmit = driver.findElement(By.id("submit"));
		btnSubmit.click();
		
		// Test actualURL with exceptedURL
		String actualURL = driver.getCurrentUrl();
		String expectedURL = "https://practicetestautomation.com/practice-test-login/admin";

		Assert.assertEquals(actualURL, expectedURL, "Missmatch URL");
		
		// Closes only the current browser window
		driver.close();

	}

}