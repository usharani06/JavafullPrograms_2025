package com.pgms;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class makemytrip {
		
	public static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\durga\\eclipse-workspace\\Selenium_Pgms\\Driver\\chromedriver.exe");
		driver=new ChromeDriver();
	/*	driver.navigate().to("https://www.makemytrip.com/");
		Thread.sleep(2000);
		driver.findElement(By.id("fromCity")).click();
		String s="Bangkok, Thailand";
		List<WebElement> find =driver.findElements(By.xpath("//*[@id=\"react-autowhatever-1\"]//descendant::div"));	
		System.out.println("country");
		//Thread.sleep(2000);
		//driver.manage().window().maximize();
		for (WebElement f : find)
		{	
			System.out.print(f.getText());
			if(f.getText().equals(s))
			{
				//System.out.println(f);
				f.click();
				
			}
		
		}*/
		driver.get("https://www.google.com/");
		WebElement search = driver.findElement(By.className("gLFyf"));
		search.click();
		search.sendKeys("restaurants in coimbatore");
		String s="restaurants in coimbatore for lunch";
		Thread.sleep(2000);
		List<WebElement> li = driver.findElements(By.xpath("//div[@id=\"Alh6id\"]//descendant::li"));
		for (WebElement resturants : li)
		{
			System.out.println(resturants.getText());
			Thread.sleep(2000);
			if(resturants.getText().equals(s))
			{
				//System.out.println("new");
				resturants.click();
			}
		}
		

	}

}
