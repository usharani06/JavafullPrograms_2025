package com.TestNGpgms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.w3c.dom.Text;

public class parame_TestNG
{
public  static WebDriver driver;
	@BeforeClass
	public void browser_Launch() throws InterruptedException
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\durga\\eclipse-workspace\\Selenium_Pgms\\Driver\\chromedriver.exe");
		driver= new ChromeDriver();
		Thread.sleep(2000);
	}
	
	
	public void url_Launch()
	{
		//driver.get("https://www.amazon.in/");
		driver.get("https://accounts.google.com/v3/signin/identifier?continue=https%3A%2F%2Fmail.google.com%2Fmail%2Fu%2F0%2F&emr=1&followup=https%3A%2F%2Fmail.google.com%2Fmail%2Fu%2F0%2F&ifkv=ASKXGp0FVS3wzfUByyIMwAFeYr-TDKIsg5bdRzZ_YSpQ-5GDqR-g7eqYGFvpbCaNVb2INQc158j1SA&osid=1&passive=1209600&service=mail&flowName=GlifWebSignIn&flowEntry=ServiceLogin&dsh=S-804512541%3A1704623355980931&theme=glif");
		
	}
	@Test
	public void text()
	{
		System.out.println("run");
	}
	@Test
	@Parameters({"username","password"})
	public void text(String username, String password) throws InterruptedException
	{
		driver.findElement(By.name("identifier")).click();
		Thread.sleep(2000);
		driver.findElement(By.name("identifier")).sendKeys(username);
	}

}
