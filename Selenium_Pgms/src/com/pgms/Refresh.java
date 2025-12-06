package com.pgms;

import java.awt.Desktop.Action;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.CopyUtils;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class Refresh {
	public static WebDriver driver;

	public static void main(String[] args) throws InterruptedException, IOException
	{
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\durga\\eclipse-workspace\\Selenium_Pgms\\Driver\\chromedriver.exe");
		driver= new ChromeDriver();
		driver.navigate().to("https://www.amazon.in/");
		driver.manage().window().maximize();
		WebElement head = driver.findElement(By.id("nav-main"));
		System.out.println(head.getText());
		driver.findElement(By.id("twotabsearchtextbox")).click();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("ip");
		String s="hone 13 pro";
		Thread.sleep(2000);
		List<WebElement> list = driver.findElements(By.xpath("//div[@class=\"left-pane-results-container\"]//descendant::span"));
		for (WebElement webElement : list) 
		{
			System.out.println("loop");
			System.out.println(webElement.getText());
			Thread.sleep(2000);
			File f=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(f,new File("F:\\Selenium\\screen.jpg"));
			if(webElement.getText().equals(s))
			{
				webElement.click();
				System.out.println("clicked");
				break;
			}
		}	
		Thread.sleep(2000);
		WebElement scroll = driver.findElement(By.xpath("//div[@class=\"sg-col-20-of-24 s-matching-dir sg-col-16-of-20 sg-col sg-col-8-of-12 sg-col-12-of-16\"]//descendant::span"));
		/*JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("aruguments[0].scrollIntoView;",scroll);*/
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1000)", "");
		System.out.println("Scroll");
		driver.findElement(By.xpath("//span[text()='Apple iPhone 13 (128GB) - Midnight']")).click();
		Set<String> win = driver.getWindowHandles();
		for (String wins : win)
		{
			driver.switchTo().window(wins);
		}
		JavascriptExecutor js1=(JavascriptExecutor)driver;
		js1.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(2000);
	//	driver.switchTo().frame(0);
		driver.findElement(By.id("buy-now-button")).click();
		
		

		
		}
}

