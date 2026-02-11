package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider {
	LoginPage lp;
	WebDriver driver;

	@BeforeMethod
	void setup() {
		driver = new ChromeDriver();
		driver.get("https://javabykiran.in/other/CC/login");
		lp = new LoginPage(driver);
	}

	@AfterMethod
	void tearDown() {
		driver.quit();
	}

	@Test(dataProvider = "Logintd")
	void testLoginPage(String email, String password, String isTrue) {

		lp.email(email);
		lp.password(password);
		lp.remember();
		lp.submit();
		
		if(isTrue.equals("1"));
		{
			Assert.assertEquals(driver.getTitle(), "Welcome","Tittle missmatch!!");
		}else if(isTrue.equals("2"));{
			Assert.assertEquals(lp.errorEmail(), "Please enter a valid email address.");
		}else if(isTrue.equals("3"));
		{
           Assert.assertEquals(lp.passwordError(), "Invalid username or password");
           }else if (isTrue.equals("4")) 
           {
        	   Assert.assertEquals(lp.errorEmail(), "please enter a valid email address");
           }
			
		}

@DataProvider(name="Logintd")
	public String[][] LogintestData() {
		String data[][] = new String[4][3];

		// set1
		data[0][0] = "iranna@gamil.com";
		data[0][1] = "Iranna@123";
		data[0][2] = "1";

		// set2
		data[1][0] = "@gmail.comiranna";
		data[1][1] = "Iranna@123";
		data[1][2] = "2";

		// set3
		data[2][0] = "inna@gamil.com";
		data[2][1] = "@@##1233";
		data[2][2] = "3";

		// set4
		data[3][0] = "inna@gamil.com";
		data[3][1] = "@@##1233";
		data[3][2] = "4";
		return data;
	}

}
