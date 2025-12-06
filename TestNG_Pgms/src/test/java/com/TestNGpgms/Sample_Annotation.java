package com.TestNGpgms;

import java.io.File;


import org.junit.Ignore;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Sample_Annotation {
	public  static WebDriver driver;
	@BeforeClass
	public void browser_Launch()
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\durga\\eclipse-workspace\\Selenium_Pgms\\Driver\\chromedriver.exe");
		driver= new ChromeDriver();
	}
	
	@BeforeMethod
	public void url_Launch()
	{
		//driver.navigate().to("https://www.amazon.in/");
		driver.get("https://www.amazon.in/");
		
	}
	
	@Ignore      // is used to ignore the test
	@Test(priority = -4,enabled = false) //enable false is also used to ignore
	
	public void tilte_Print() throws InterruptedException 
	  {
		WebElement head = driver.findElement(By.xpath("//div[@id=\"nav-main\"]"));
		System.out.println(head.getText());
		Thread.sleep(2000);
	  }
	
	@Test(priority = -3)
	public void click_Searchbox() throws InterruptedException 
	  {	
		driver.findElement(By.id("twotabsearchtextbox")).click();
			
	  }
	
	@Test(priority = 1)
	public void text_ToSearchbox() throws InterruptedException 
	  {
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone");
			Thread.sleep(2000);
			}
	
	
	@Test(priority = -5)
	public void maximize()
	{
		driver.manage().window().maximize();
	}
	
	
	@Test(invocationCount = 2,priority = 3) // it will do the action number of times
	public void syso_print()
	{
		
		System.out.println("Searched");
	}
	
	@Test(groups = "fruits",dependsOnMethods = "apple") // depend method is used for one method depend on other method to run
	public void orange() {
		// TODO Auto-generated method stub
		System.out.println("orange");
	}
	
	@Test(groups = "fruits",priority = 0,enabled = false)
	public void apple()
	{
		// TODO Auto-generated method stub
		System.out.println("apple");
	}
	
	@Test(groups = "Vegetables")
	public void cabage()
	{
		// TODO Auto-generated method stub
		System.out.println("cabage");
	}
	
	@Test(groups = "Vegetables")
	public void carrot()
	{
		// TODO Auto-generated method stub
		System.out.println("carrot");
	}
	@AfterClass
	public void close()
	{
		driver.close();
	}
}
