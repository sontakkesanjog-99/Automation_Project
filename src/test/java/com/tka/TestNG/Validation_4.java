package com.tka.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Validation_4 {
	@Test(enabled =true)
	public void testLinkedEnable() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		WebElement linkprivacypolicy = driver.findElement(By.linkText("Privacy Policy"));
		boolean isEnable = linkprivacypolicy.isEnabled();
		if (isEnable) {
			linkprivacypolicy.click();
		} else {
			System.out.println("privacy policy element is not enable for click!!!");
		}
		Assert.assertTrue(isEnable);
	}

	@Test(enabled = true)
	public void testCheck() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");

		WebElement maleRediobutton = driver.findElement(By.xpath("//input[@value='Male']"));
		maleRediobutton.click();
		boolean isSelect = maleRediobutton.isSelected();
		System.out.println(isSelect);
	}

	@Test(enabled = true)
	public void testPageSource() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");

		String pageSource = driver.getPageSource();
		System.out.println(pageSource);

		Assert.assertTrue(pageSource.contains("Register"));

	}

}
