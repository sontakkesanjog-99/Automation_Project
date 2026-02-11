package com.tka.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Action_Demo2 {
	WebDriver driver;

	@BeforeMethod
	void setup() {
		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();

	}

	@Test
	void testKeybord1() {
		// Enter Keyboard keys
		WebElement txtSearch = driver.findElement(By.name("q"));
		txtSearch.sendKeys("Seleninm.dev", Keys.ENTER);
		Actions ac = new Actions(driver);
		ac.sendKeys(txtSearch, Keys.ENTER).perform();
	}

	@Test
	void testKayword2() {
		// Copy Paste
		driver.get("https://demo.automationtesting.in/Register.html");

		WebElement txtFirstName = driver.findElement(By.xpath("//input[@placeholder='First Name']"));
		WebElement txtEmail = driver.findElement(By.xpath("//input[@type='email']"));

		txtFirstName.sendKeys("Welcome");
		Actions ac = new Actions(driver);

		// Control+A
		ac.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
		// Control+C
		ac.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
		// Press Tab
		ac.sendKeys(Keys.TAB).perform();
		// Control+V
		ac.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();

		ac.keyDown(txtEmail, Keys.CONTROL).sendKeys("V").perform();

	}

}
