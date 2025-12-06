package com.pgms;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Interview {
	
	
public static WebDriver driver;
	public static void main(String[] args) throws InterruptedException 
	{
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\durga\\eclipse-workspace\\Selenium_Pgms\\Driver\\chromedriver.exe");
		driver= new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@name=\"username\"]")).sendKeys("Admin");
		driver.findElement(By.xpath("//*[@name=\"password\"]")).sendKeys("admin123");
		driver.findElement(By.xpath("//*[@type=\"submit\"]")).click();
		System.out.println("Login completed ");
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//*[@class=\"oxd-main-menu-item-wrapper\"])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[text()=' Add ']")).click();
		Thread.sleep(2000);
		WebElement s = driver.findElement(By.xpath("(//*[@class=\"oxd-icon bi-caret-down-fill oxd-select-text--arrow\"])[1]"));
		s.click();
		//JavascriptExecutor js = (JavascriptExecutor) driver;
		System.out.println("jhbkj");
	    driver.findElement(By.xpath("(//*[text()='Admin'])[3]")).click();
		
	}

}
