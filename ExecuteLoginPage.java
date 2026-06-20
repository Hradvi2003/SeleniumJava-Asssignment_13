package com.execute.loginPage;

import java.io.File;
import java.io.FileInputStream;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.opncart.login.LoginOpenCart;

import helper.BrowserFactory;

public class ExecuteLoginPage {
	
	@Test
	public void validateUserExecution() throws Exception
	{
		WebDriver driver = BrowserFactory.BrowserOption("chrome", "https://demo.opencart.com/en-gb?route=account/register");
		LoginOpenCart initElements = PageFactory.initElements(driver, LoginOpenCart.class);
		Thread.sleep(5000);
		
		File src = new File("D:\\OneDrive - Coforge Limited\\Desktop\\Assignments\\Assignment 11\\Assignment 13\\register.csv");
		FileInputStream file = new FileInputStream(src);
		XSSFWorkbook wb = new XSSFWorkbook(file);
		XSSFSheet sheet1 = wb.getSheetAt(0);
		
		String fName = sheet1.getRow(0).getCell(0).getStringCellValue();
		System.out.println("Data0 : " +fName);
		
		String lName = sheet1.getRow(0).getCell(1).getStringCellValue();
		System.out.println("Data1 : "+lName);
		
		String email = sheet1.getRow(0).getCell(2).getStringCellValue();
		System.out.println("Data1 : "+email);
		
		String password = sheet1.getRow(0).getCell(3).getStringCellValue();
		System.out.println("Data1 : "+password);
		
		
		initElements.login_OpenCart(fName,lName,email,password);
		Thread.sleep(5000);	
	}

}
