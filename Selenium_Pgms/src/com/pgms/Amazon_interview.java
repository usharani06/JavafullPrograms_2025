package com.pgms;

import java.io.File;
import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Amazon_interview {
	

public  static WebDriver driver;
		public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
			System.setProperty("webdriver.chrome.driver","F:\\Selenium Notes\\chromedriver-win64\\chromedriver.exe");
			driver= new ChromeDriver();
			driver.navigate().to("https://www.amazon.in/");
			driver.manage().window().maximize();
			Thread.sleep(2000);
			WebElement search = driver.findElement(By.id("twotabsearchtextbox"));
			search.click();
			String s="15 pro max";
			search.sendKeys("iphone");
			Thread.sleep(2000);
			List<WebElement> find = driver.findElements(By.xpath("//div[@class=\"left-pane-results-container\"]//descendant::span"));
			for (WebElement f2: find) 
			{
				//System.out.println(f2.getText());
				//Thread.sleep(2000);
				if(f2.getText().equals(s))
				{
					
					//Thread.sleep(2000);
					System.out.println("loop");
					f2.click();
					//Actions a= new Actions(driver);
					//a.click().build().perform();
					
				}
				System.out.println("helo");
				Thread.sleep(2000);
				
			}
		/*	File f=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(f,new File(""));*/

	}

}
