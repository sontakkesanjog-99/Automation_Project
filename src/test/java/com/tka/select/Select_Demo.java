package com.tka.select;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Select_Demo {
	WebDriver driver;

	@BeforeMethod
	void setup() {
		driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
		driver.manage().window().maximize();
	}

	@Test
	void testDropdownList() {
		WebElement skillDropDown = driver.findElement(By.id("Skills"));
		Select sc = new Select(skillDropDown);
		// sc.selectByIndex(10);
		// sc.deselectByValue("Android");
		sc.selectByVisibleText("Content Management Systems (CMS)");
		WebElement selectedValue = sc.getFirstSelectedOption();
		System.out.println(selectedValue.getText());
		List<WebElement> allOptions = sc.getOptions();
		for (WebElement webElement : allOptions) {
			System.out.println(webElement.getText());
		}

	}

	@Test
	void testMultiSelect() {
		WebElement mutliDropdown = driver.findElement(By.id("msdd"));
		mutliDropdown.click();
		List<WebElement> allOptions = driver.findElements(By.xpath("//ul[contains(@class,'ui-widget-content')]/li/a"));
		for (WebElement option : allOptions) {
			String textOptions = option.getText();

			if (textOptions.contains("Hindi") || textOptions.contains("German") || textOptions.contains("French"));{
				option.click();

			}

		}
	}
	@Test
	void testMultiSelect2() {
		driver.findElement(By.c	)
		
	
	}
}
