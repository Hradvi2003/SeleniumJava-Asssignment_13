package com.opncart.login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginOpenCart {
	
	WebDriver driver;

	public LoginOpenCart(WebDriver driver)
	{
		this.driver = driver;
	}
	
	@FindBy(name = "firstname")
	WebElement firstName;
	
	@FindBy(name = "lastname")
	WebElement lastName;

	@FindBy(name = "email")
	WebElement email;

	@FindBy(name = "password")
	WebElement password;
	
	@FindBy(xpath="//button[normalize-space()='Continue']")
	WebElement termsAndCondition;

	@FindBy(xpath = "//button[normalize-space()='Continue']")
	WebElement loginbtn;
	
	

	public void login_OpenCart(String fName, String lName,String eMail,String pass) 
	{
		firstName.sendKeys(fName);
		lastName.sendKeys(lName);
		email.sendKeys(eMail);
		password.sendKeys(pass);
		termsAndCondition.click();
		loginbtn.click();
	}

}
