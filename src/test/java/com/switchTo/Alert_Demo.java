package com.switchTo;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Alert_Demo {
	WebDriver driver;
	
@BeforeMethod
void setup() {
	driver=new ChromeDriver();
	driver.get("https://demo.automationtesting.in/Alerts.html");
	driver.manage().window().maximize();
	
}
@Test
void testAlert() throws InterruptedException
{
	driver.findElement(By.xpath("//button[@class='btn btn-danger']")).click();
	
	Alert al=driver.switchTo().alert();
	Thread.sleep(4000);
	al.accept();
	
	
	
}
}
