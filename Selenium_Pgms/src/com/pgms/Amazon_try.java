package com.pgms;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Amazon_try {
	public static WebDriver driver;
	//ROBOT CLASS

	public static void main(String[] args) throws InterruptedException, AWTException
	{
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\durga\\eclipse-workspace\\Selenium_Pgms\\Driver\\chromedriver.exe");
		driver=new ChromeDriver();
		driver.navigate().to("https://www.amazon.in/");
		driver.manage().window().maximize();
		/*WebElement header = driver.findElement(By.id("nav-xshop-container"));
		System.out.println(header);
		Thread.sleep(2000);
		driver.findElement(By.linkText("Today's Deals")).click();
		WebElement fin = driver.findElement(By.xpath("//img[@alt=\"High Performance Intel core i5 and i7 Laptops\"]"));
		JavascriptExecutor js=  (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();",fin);
		fin.click();
		//To diplay with in the list
		/*
		List<WebElement> elem = driver.findElements(By.xpath("//ul[@class=\"a-unordered-list a-nostyle a-horizontal a-spacing-none\"]//li"));
		for (WebElement value : elem)
		{
			System.out.println(value.getText());
		}
		*/
		/*driver.findElement(By.xpath("(//*[@title=\"HONOR [SmartChoice] MagicBook X14 (2023), 12th Gen Intel Core i5-12450H (16GB/512GB NVMe SSD, 14-inch (35.56 cm) FHD IPS Anti-Glare T&amp;L Laptop/Win 11/Backlit Keyboard/Fingerprint Login/1.43Kg), Gray\"])[2]")).click();
		System.out.println("Buy now");
		driver.findElement(By.xpath("//*[@id=\"buy-now-button\"]")).click();*/
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Mobile");
		Thread.sleep(2000);
		//driver.findElement(By.xpath("//div[@id=\"nav-flyout-searchAjax\"]//descendant::span[text()=' under 15000']//parent::div[@class=\"s-suggestion s-suggestion-ellipsis-direction\"]")).click();
		
		Robot r=new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		
		
	}		
	

}
