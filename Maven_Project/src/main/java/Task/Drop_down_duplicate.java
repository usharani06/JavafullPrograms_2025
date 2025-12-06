package Task;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Drop_down_duplicate
{
	public static WebDriver driver;
	public static void main(String[] args) throws InterruptedException
	{
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","F:\\Selenium Notes\\chromedriver-win64\\chromedriver.exe");
		driver= new ChromeDriver();
		driver.navigate().to("https://testautomationcentral.com/demo/dropdown.html");
		Thread.sleep(2000);
		List<WebElement> findElements = driver.findElements(By.xpath("//*[@class=\"form-select block w-full mt-1\"][1]"));
		//Select s= new Select(findElement);
		//s.selectByIndex(2);
		LinkedHashSet<String> set= new LinkedHashSet<String>();
		for( WebElement e:findElements)
		{
			if(set.contains(e))
			{
				System.out.println("Duplicate");
				//System.out.println(e);
				
			}
			else
			System.out.println("Noduplicate");
			
	}
		
	}	

	}


