package com.pgms;

import java.util.ArrayList;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandling_JavaScript 
{
	public static WebDriver driver;
	public static void main(String[] args) throws InterruptedException
	{
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "F:\\Selenium Notes\\chromedriver-win64\\chromedriver.exe");
		driver=new ChromeDriver();
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(document.body.scrollHeight, 400)");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"PopUp\"]")).click();
		ArrayList<String> li= new ArrayList<String>(driver.getWindowHandles());
		driver.switchTo().window(li.get(2));
		String title2 = driver.getTitle();
		System.out.println("Index 2" +title2);
		//driver.close();
		Thread.sleep(4000);
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js1.executeScript("window.scrollTo(document.body.scrollHeight, 500)");
		driver.switchTo().window(li.get(1));
		driver.navigate().to("https://www.google.com/");
		String title1 = driver.getTitle();
		System.out.println("Index 1" +title1);
		driver.close();
		Thread.sleep(4000);
		driver.switchTo().window(li.get(0));
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[text()= 'Prompt Alert']")).click();
		String text = driver.switchTo().alert().getText();
		driver.switchTo().alert().accept();
		System.out.println("Alert print :" +text);
		driver.quit();

	}

}
