package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	@FindBy(name = "username")
	WebElement txtEmail;
	@FindBy(name = "password")
	WebElement txtPassword;
	@FindBy(name = "remember")
	WebElement checkremember;
	@FindBy(xpath = "//button[@name='submit']")
	WebElement btnLogin;
	@FindBy(id = "login-username-error")
	WebElement emailErrorText;
	@FindBy(xpath = "//li[text()='Invalid username or password']")
	WebElement passworderrorText;

	public LoginPage(WebDriver driver) {

		PageFactory.initElements(driver, this);
	}

	public void email(String emailid) {
		txtEmail.sendKeys(emailid);
	}

	public void password(String pass) {
		txtPassword.sendKeys(pass);
	}

	public void remember() {
		checkremember.click();
	}

	public void submit() {
		btnLogin.click();
	}

	public String errorEmail() {
		return emailErrorText.getText();
	}

	public String passwordError() {
		return passworderrorText.getText();
	}
}
