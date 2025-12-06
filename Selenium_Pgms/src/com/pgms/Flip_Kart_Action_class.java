package com.pgms;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Flip_Kart_Action_class {
	public static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "F:\\Selenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		//WebElement search = driver.findElement(By.xpath("//div[@class=\"_2SmNnR\"]"));
		//search.click();
		System.out.println("search product");
		// selection saree from fashion  category
		WebElement find = driver.findElement(By.xpath("//*[te, xt()='Fashion']"));
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		act.moveToElement(find).build().perform();
		WebElement sub = driver.findElement(By.xpath("//a[text()='Women Ethnic']"));
		Actions act2 = new Actions(driver);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		act2.moveToElement(sub).build().perform();
		WebElement sub_sub = driver.findElement(By.xpath("//a[text()='Women Sarees']"));
		Actions act3=new Actions(driver);
		act3.moveToElement(sub_sub).build().perform();
		sub_sub.click();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		//Scroll down
		System.out.println("scroll");
		WebElement saree = driver.findElement(By.xpath("(//*[@class=\"CXW8mj\"])[10]"));
		System.out.println("Saree selected");
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();",saree);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	//	saree.click();
		System.out.println("END");
		 
		

	}

}
