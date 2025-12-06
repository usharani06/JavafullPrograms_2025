package com.pgms;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.bouncycastle.math.ec.rfc7748.X25519.Friend;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class N_trail 
{
	public static WebDriver driver;
	public static void main(String[] args) throws InterruptedException
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\durga\\eclipse-workspace\\Selenium_Pgms\\Driver\\chromedriver.exe");
		driver= new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		Thread.sleep(2000);
		WebElement cho = driver.findElement(By.xpath("//*[@id=\"nav-link-amazonprime\"]"));
		Actions act=new Actions(driver);
		act.moveToElement(cho).build().perform();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]")).sendKeys("lipst");
		String s="ick palette";
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		 List<WebElement> f = driver.findElements(By.xpath("//*[@class=\"left-pane-results-container\"]//descendant::span"));
		{
			for (WebElement h : f) 
			{
				driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
				System.out.println("loop");
			
			if(h.getText().equals(s))
			{
				h.click();
			}
		}
	}
}
}