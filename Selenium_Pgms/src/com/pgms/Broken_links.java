package com.pgms;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.net.ssl.HttpsURLConnection;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Broken_links {

	public static WebDriver driver;

	public static void main(String[] args) throws IOException, InterruptedException 
	{
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","F:\\\\Selenium Notes\\\\chromedriver-win64\\chromedriver.exe");	
		driver= new ChromeDriver();
		driver.get("https://en.wikipedia.org/wiki/Wiki");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		List<WebElement> links = driver.findElements(By.linkText("a"));
		System.out.println("No of links in the page :" +links.size());
		File file =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(file, new File("F:\\Usha doc\\Tcs-20230715T165802Z-001\\Tcs\\l.jpge"));
		for(int i=0;i<=links.size()-1;i++)
		{
			WebElement url = links.get(i); // getting the first URL
			String attribute = url.getAttribute("href"); //Getting the attribute
			URL morelink= new URL(attribute);
			HttpsURLConnection http=(HttpsURLConnection)morelink.openConnection();// have to create connection of URL object
			Thread.sleep(2000);
			http.connect();
			int responseCode = http.getResponseCode();// return the response code
			System.out.println(responseCode);
			
			if( responseCode>400)
			{
				System.out.println("broken link");
			}
			else
			{
				System.out.println(" No broken links");
			}
		}
		driver.close();
		}

}
