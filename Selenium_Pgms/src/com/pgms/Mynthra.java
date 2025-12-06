package com.pgms;

import java.nio.channels.GatheringByteChannel;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mynthra {
	public static WebDriver driver;

	public static void main(String[] args) throws InterruptedException 
	{
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\durga\\eclipse-workspace\\Selenium_Pgms\\Driver\\chromedriver.exe");
		driver= new ChromeDriver();
		driver.navigate().to("https://www.nykaafashion.com/?utm_content=ads&utm_source=GooglePaid&utm_medium=Search&utm_campaign=Search_NykaaFashion&utm_term=Brand_Core&gad_source=1&gclid=Cj0KCQiA5fetBhC9ARIsAP1UMgF29wzK-hJgl-VM5Q6icrPcPiARSw75lS7eYc-K2C0djAR4HYkDEkoaAiftEALw_wcB");
		driver.manage().window().maximize();
		List<WebElement> heading = driver.findElements(By.xpath("//div[@class=\"css-1d51i1k\"]"));
		for (WebElement head : heading) 
		{
			System.out.println(head.getText());
		}
		// click men
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		//Thread.sleep(2000);
		WebElement men = driver.findElement(By.xpath("(//*[text()='Men'])[1]"));
		Actions act=new Actions(driver);
		act.moveToElement(men).build().perform();
		// click Topwear 
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		WebElement topwear = driver.findElement(By.xpath("(//*[text()='Topwear'])[1]"));
		Actions act1=new Actions(driver);
		act1.moveToElement(topwear).build().perform();
		// click T-shirts
		WebElement shirt =driver.findElement(By.xpath("(//*[text()='T-shirts'])[1]"));
		Actions act2=new Actions(driver);
		act2.moveToElement(shirt).build().perform();
		shirt.click();
		Set<String> wins = driver.getWindowHandles();
		for (String string : wins) 
		{
			driver.switchTo().window(string);
		}
		driver.findElement(By.xpath("//*[@placeholder=\"Search for products, styles, brands\"]")).click();
		driver.findElement(By.xpath("//*[@placeholder=\"Search for products, styles, brands\"]")).sendKeys("shoes");
		String s="Sports Shoes";
		Thread.sleep(2000);
		List<WebElement> findElements = driver.findElements(By.xpath("//div[@class=\"css-d0nrs2\"]//descendant::div"));
		for (WebElement selet_sho : findElements) 
		{
			if(selet_sho.getText().equals(s))
			{
				Thread.sleep(2000);
				selet_sho.click();
			}
		}
		//Thread.sleep(2000);
		//driver.navigate().refresh();
		System.out.println("refresh");
		WebElement scr = driver.findElement(By.xpath("(//div[@class=\"css-nkwpjp\"]//ancestor::*[@class=\"css-1t10dtm\"])[10]"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoViews;", scr);

	}

}
