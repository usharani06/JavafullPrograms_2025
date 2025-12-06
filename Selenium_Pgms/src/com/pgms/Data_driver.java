package com.pgms;



import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Data_driver {
	public static WebDriver driver;

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\durga\\eclipse-workspace\\Selenium_Pgms\\Driver\\chromedriver.exe");
		driver= new ChromeDriver();
		driver.navigate().to("https://www.netflix.com/in/");
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.findElement(By.xpath("//a[@class=\" e1ax5wel1 ew97par0 default-ltr-cache-1clcoym e1ff4m3w1\"]")).click();
		File file= new File("F:\\Selenium\\Netflix.xlsx");
		FileInputStream stream=new FileInputStream(file);
		Workbook wb=new XSSFWorkbook(stream);
		//read inside street
		Sheet s=wb.getSheet("Sheet1");
		int rowcount=s.getLastRowNum()-s.getFirstRowNum();
		System.out.println("Total row count:" +rowcount);
		for (int i=0;i<=rowcount+1;i++)
		{
			Row row=s.getRow(i);
			for(int j=0;j<=row.getLastCellNum();j++)
			{
				
				System.out.println(row.getCell(j));
				Cell w=row.getCell(j);
			}
		}
		
					
	
		
		
		
		

	}

}
