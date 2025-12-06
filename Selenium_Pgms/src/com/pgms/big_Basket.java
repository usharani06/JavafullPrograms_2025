package com.pgms;

import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class big_Basket {
	public static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","F:\\Selenium - jars\\chromedriver.exe");	
		driver= new ChromeDriver();
		driver.get("https://www.bigbasket.com/?nc=logo");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		List<WebElement> header = driver.findElements(By.xpath("//*[@class=\"grid grid-flow-col p-1 lg:gap-x-7.5 xl:gap-x-11.5\"]"));
		for (WebElement hea : header) 
		{
			System.out.println(hea.getText());
		}
		driver.findElement(By.xpath("(//input[@type=\"text\"])[2]")).sendKeys("cabbage");
		String s="Red Cabbage - Medium";
		//Thread.sleep(2000);
		List<WebElement> sel = driver.findElements(By.xpath("//*[@class=\"QuickSearch___StyledMenuItem-sc-rtz2vl-4 ibNDA-d\"]//descendant::span"));
		for (WebElement val : sel) 
		{
			Thread.sleep(2000);
			if(val.getText().equals(s))
			{
				System.out.println("cho");				
				val.click();
			}
		}
			System.out.println("add to cart");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//*[@class=\"flex flex-col lg:w-60 xl:w-82\"]")).click();
			
				
		}
		}


