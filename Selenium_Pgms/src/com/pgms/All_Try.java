package com.pgms;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class All_Try 
{	
	public static WebDriver driver;

	public static void main(String[] args) throws InterruptedException 
	{
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","F:\\Selenium Notes\\chromedriver-win64\\chromedriver.exe");
		driver= new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		List<WebElement> list = driver.findElements(By.id("nav-xshop-container"));	
		Thread.sleep(2000);
		//driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		for (WebElement list_heading : list)
		{
			System.out.println(list_heading.getText());
		}
		Thread.sleep(2000);
		WebElement search = driver.findElement(By.xpath("//*[@class=\"nav-search-field \"]"));
		search.click();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("lips");
		String s="tick palette";
		List<WebElement> list2 = driver.findElements(By.xpath("//*[@class=\"autocomplete-results-container\"]//descendant::span"));
		for (WebElement product : list2) 
		{
			System.out.println(product.getText());
			if(product.getText().equals(s))
			{
				System.out.println(product.getText());
				product.click();
			}
		}
		
		}

}
