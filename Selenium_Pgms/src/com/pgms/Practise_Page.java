package com.pgms;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Practise_Page {

	public  static WebDriver driver;
	public static void main(String[] args) throws InterruptedException
	{
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\durga\\eclipse-workspace\\Selenium_Pgms\\Driver\\chromedriver.exe");
		driver= new ChromeDriver();
		driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
		Thread.sleep(2000);
		WebElement radio = driver.findElement(By.xpath("//input[@value=\"radio1\"]"));
		radio.click();
		driver.manage().window().maximize();
		Select sel=new Select (driver.findElement(By.xpath("//select[@id=\"dropdown-class-example\"]")));	
		sel.selectByIndex(2);
		WebElement check = driver.findElement(By.id("checkBoxOption3"));
		check.click();
		driver.findElement(By.id("opentab")).click();
		Set<String> wins = driver.getWindowHandles();
		for (String string : wins) 
		{
			driver.switchTo().window(string);
		}
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@class=\"main-btn\" and text()='Access all our Courses']")).click();

	}

}
