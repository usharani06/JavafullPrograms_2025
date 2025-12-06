package org.Base_class;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.concurrent.TimeUnit;

import javax.lang.model.element.Element;

import org.openqa.selenium.WebDriver.Timeouts;
import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class base_class
{
	public static ChromeDriver driver;

	public static WebDriver choose_browser(String browser)
	{
		if(browser.equalsIgnoreCase("chrome"))
		{
			System.setProperty("webdriver.chrome.driver", "C:\\Users\\durga\\eclipse-workspace\\Selenium_Pgms\\Driver\\chromedriver.exe");
			driver= new ChromeDriver();
		}
		else
			System.out.println("Error in browser");
		
		return driver;
	}
	public static void url_Launch(String url)
	{
		driver.get(url);
	}
	public static void imp_Wait()
	{
		driver.manage().timeouts().implicitlyWait(15,TimeUnit.SECONDS);
	}
	public static void window_max()
	{
		driver.manage().window().maximize();
	}
	public static void send_Text( WebElement element, String text)
	{
		element.sendKeys(text);
	}
	public static void click_Element(WebElement element)
	{
		element.click();
	}
	public static void drop_Down(WebElement element,String value)
	{
	 Select s= new Select(element);
	 s.selectByVisibleText("value");
	}
	public static void robot_class() throws AWTException
	{
		Robot r= new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
	}
}
