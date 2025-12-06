package com.pgms;

import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Driver;
import java.util.List;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Broken_Link_anothermethod 
{
	public static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException, IOException
	{
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","F:\\\\Selenium Notes\\\\chromedriver-win64\\chromedriver.exe");	
		driver= new ChromeDriver();
		driver.get("https://www.wikipedia.org/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("total link count :" +links.size());
		for(WebElement link:links)	
		{
			String attribute=link.getAttribute("href");
			URL morelink= new URL(attribute);
			HttpURLConnection http=(HttpURLConnection)morelink.openConnection();
			Thread.sleep(2000);
			http.connect();
			int responseCode = http.getResponseCode();
			if (responseCode >400)
			{
				System.out.println("Broken links");
			}
			else
				
			{
				System.out.println("No broken links");
			}
			
		}
		Thread.sleep(2000);
		driver.close();
			
		
		

	}

}
