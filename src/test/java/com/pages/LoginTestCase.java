//package com.pages;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.Assert;
//import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.Test;
//
//public class LoginTestCase {
//	LoginPage lp;
//	WebDriver driver;
//
//	@BeforeMethod
//	void setup() {
//		driver = new ChromeDriver();
//		driver.get("https://javabykiran.in/other/CC/login");
//		lp = new LoginPage(driver);
//	}
//
//	@Test
//	void testvalid() {
//
//		lp.email("iranna@gmail.com");
//		lp.password("Iranna@123");
//		lp.remember();
//		lp.submit();
//	}
//
//	@Test
//	void testInvalidUsername() {
//		lp.email("@gmail.comiranna");
//		lp.password("Iranna@123");
//		lp.remember();
//		lp.submit();
//		Assert.assertEquals(lp.errorEmail(), "Please Enter valid Username !!",
//				"Username error text is notmatch expceted text");
//	}
//
//	@Test
//	void testInvalidPassword() {
//		lp.email("iranna@gmail.com");
//		lp.password("@@#$123");
//		lp.remember();
//		lp.submit();
//	}
//
//	@Test
//	void testBothInvalid() {
//		lp.email("@gmail.comiranna");
//		lp.password("@@!!##123");
//		lp.remember();
//		lp.submit();
//
//	}
//}