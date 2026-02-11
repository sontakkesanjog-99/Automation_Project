package com.tka.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Validation_3 {
	@Test
	public void testValidTitle() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		WebElement txtUsername = driver.findElement(By.name("username"));
		txtUsername.sendKeys("student");

		WebElement txtPassword = driver.findElement(By.name("password"));
		txtPassword.sendKeys("Password123");

		WebElement btnSumbit = driver.findElement(By.id("submit"));
		btnSumbit.click();

		WebElement headingtext = driver.findElement(By.tagName("h1"));
		String actualHeadingText = headingtext.getText();
		String exceptedHeadingText = "Admin Dashbord";
		Assert.assertEquals(actualHeadingText, exceptedHeadingText, "heading text are not match!!!");

		WebElement btnLogout = driver.findElement(By.linkText("Log out"));
		boolean isdisplay = btnLogout.isDisplayed();
		Assert.assertTrue(isdisplay, "logout button not display on the new page");

	}

}
