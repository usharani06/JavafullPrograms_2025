package com.pgms;

import java.util.Scanner;

import org.apache.commons.collections4.multiset.SynchronizedMultiSet;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Multiple_Browser
{
	
	public static WebDriver driver;
	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		System.out.println("Enter browser name :");
		Scanner s= new Scanner(System.in);
		String browser_Name=s.next();
		if(browser_Name.equalsIgnoreCase("chrome"))
		{
			System.setProperty("webdriver.chrome.driver", "C:\\Users\\durga\\eclipse-workspace\\Selenium_Pgms\\Driver\\chromedriver.exe");
			driver = new ChromeDriver();
			driver.get("https://www.youtube.com/");
		}
		else
		{
			System.out.println("close");
		}
		

	}

}
