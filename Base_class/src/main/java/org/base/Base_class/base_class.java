package org.base.Base_class;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class base_class {
	
	public static WebDriver driver;

	
		// TODO Auto-generated method stub
		public static WebDriver driver_Launch(String browser)
		{
			if(browser.equalsIgnoreCase("chrome"))
			{
			System.setProperty("webdriver.chrome.driver", "C:\\Users\\durga\\eclipse-workspace\\Selenium_Pgms\\Driver\\chromedriver.exe");
			driver= new ChromeDriver();
			}
			else
			{
				System.out.println("Browser error");
			}
			return driver;
		}
		
		public static void url_launch(String URL)
		{
			driver.get(URL);
		}
		public static void imp_wait()
		{
			driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		}
		public static  void window()
		{
			driver.manage().window().maximize();
		}
			
	}


