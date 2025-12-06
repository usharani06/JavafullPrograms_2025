package run_classes;

import java.awt.AWTException;

import org.Base_class.base_class;
import org.Base_class.base_class;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Pom.Search_product;

public class Run_Class extends base_class {
	public static WebDriver driver=base_class.choose_browser("chrome");
	public static Search_product s =new Search_product(driver);
	
	public static void main(String[] args) throws AWTException 
	{
		// TODO Auto-generated method stub
		url_Launch("https://www.bigbasket.com/?utm_source=google&utm_medium=cpc&utm_campaign=Brand-T2&gad_source=1&gclid=CjwKCAiAzc2tBhA6EiwArv-i6V_SlLK3eDsnnGGX-y5FJO1rSPjrpbDow0IzVNw5P3vGFpcl2eRnixoCihQQAvD_BwE");
		 imp_Wait();
		 window_max();
		click_Element(s.getSearch());
		send_Text(s.getValue(),"cabbage");
//		robot_class();
		click_Element(s.getDropclick());
//		JavascriptExecutor js=(JavascriptExecutor) driver;
//		js.executeScript("arguments[0].click();", s.getDropclick());
		

	}

	
		
	

}
