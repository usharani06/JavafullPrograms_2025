package com.TestNGpgms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Try_all {
	public static WebDriver driver;
	@BeforeClass
	public void driver_declaration()
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\durga\\eclipse-workspace\\Selenium_Pgms\\Driver\\chromedriver.exe");
		driver=new ChromeDriver();
	}

	@BeforeMethod
	public void url_Launch()
	{
		//driver.get("https://www.google.com/");
		//driver.close();
		System.out.println("WELCOME");
	
	}
	
	@Test(enabled = false)
	public void group()
	{
		System.out.println("enable false");
	}
	
	@Test(priority=1,enabled = false)
	public void priority1()
	{
		System.out.println("priority 1 still enable false");
	}
	@Test(priority=2,enabled = true)
	public void priority2()
	{
		System.out.println("priority 2 still enable true ");
	}
	@Test(invocationCount = 10)
	public void invo()
	{
		System.out.println("invocationCount is 10 so printiting 10 times ");
	}
}
