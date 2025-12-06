package com.pgms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class Parent_xpath
{
	public static WebDriver driver;
	public static void main(String[] args) throws InterruptedException 
	{
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "F:\\Selenium - jars\\chromedriver-win64\\chromedriver.exe");
		driver= new ChromeDriver();
		driver.get("https://www.google.com/");
		WebElement e= driver.findElement(By.xpath("//*[@class=\"gLFyf\"]"));
		e.click();
		Thread.sleep(2000);
		e.sendKeys("News7");
}
}
