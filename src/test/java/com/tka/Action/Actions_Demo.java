package com.tka.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Actions_Demo {
	WebDriver driver;

	@BeforeMethod
	void setup() {
		driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
		driver.manage().window().maximize();

	}

	@Test
	void testMouse1() {
		// Right Click
		Actions ac = new Actions(driver);
		ac.contextClick().perform();

	}

	@Test
	void testMouse2() {
		// Drag and Drop
		driver.get("https://demo.automationtesting.in/Static.html");
		WebElement sourceElement = driver.findElement(By.id("angular"));
		WebElement targetElement = driver.findElement(By.id("droparea"));
		Actions ac = new Actions(driver);
		ac.dragAndDrop(sourceElement, targetElement).perform();

	}
	@Test
	void testMouse3(){
		//Scrolling
		driver.get("https://demo.automationtesting.in/Register.html");
		Actions ac=new Actions(driver);
		ac.scrollByAmount(0, 300).perform();
		ac .scrollToElement(driver.findElement(By.xpath("// a[@class='link facebook']"))).perform();
		//Double Click
		ac.doubleClick(driver.findElement(By.xpath("//h1[text()='Automation Demo Site']"))).perform();
		//Move To Element
		ac.moveToElement(driver.findElement(By.linkText("SwitchTo"))).perform();
		
	}
}
