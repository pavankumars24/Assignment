package com.assignment.Demo;


import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import Pompackage.HomePage;
import Pompackage.LoginPage;


public class Base {
	public static ChromeOptions option;
	public static WebDriver driver;
	@BeforeTest
	public void openBrowser() 
	{
		option=new ChromeOptions();
		option.addArguments("--incognito");
		driver=new ChromeDriver(option);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@BeforeMethod
	public void login() throws IOException, InterruptedException
	{
		Excellib f= new Excellib();
		String url = f. excelData("Datainfo", 1, 0);
		String un = f. excelData("Datainfo", 4, 0);
		String pw = f. excelData("Datainfo", 4, 1);
		
		driver.get(url);
		LoginPage lg=new LoginPage(driver);
		
		lg.setLogin(un, pw);
	}

	@AfterMethod
	public void logout() throws InterruptedException
	{

		HomePage hp=new HomePage(driver);
		hp.setLogout();
		Reporter.log("Successfully Logout", true);
	}

	@AfterTest
	public void closeBrowser() throws InterruptedException
	{
	
		driver.quit();
	}


}

	

		
		
		

