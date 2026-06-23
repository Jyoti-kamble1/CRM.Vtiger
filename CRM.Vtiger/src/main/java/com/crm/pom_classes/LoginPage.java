package com.crm.pom_classes;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	
	@FindBy(xpath="//input[@name='user_name']")
	private WebElement nameIpt;
	
	@FindBy(name="user_password")
	private WebElement pwdIpt;
	
	
	@FindBy(id="submitButton")
	private WebElement lgnBtn;
	
	
	public WebDriver getDriver() {
		return driver;
	}


	public WebElement getNameIpt() {
		return nameIpt;
	}


	public WebElement getPwdIpt() {
		return pwdIpt;
	}


	public WebElement getLgnBtn() {
		return lgnBtn;
	}


	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void login(String userName, String pwd) {
		nameIpt.sendKeys(userName);
		pwdIpt.sendKeys(pwd,Keys.ENTER);
	}
}
