package com.pgms;
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon_compltry
{
	public static WebDriver driver;
	public static void main(String[] args) throws InterruptedException, AWTException 
	{
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "F:\\\\\\\\Selenium Notes\\\\\\\\chromedriver-win64\\\\chromedriver.exe");
		driver= new ChromeDriver();
		driver.navigate().to("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_7hz2t19t5c_e&adgrpid=155259815513&hvpone=&hvptwo=&hvadid=678802104188&hvpos=&hvnetw=g&hvrand=11450592242445223987&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9302713&hvtargid=kwd-10573980&hydadcr=14453_2371562");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement head = driver.findElement(By.xpath("//div[@id=\"nav-main\"]"));
		System.out.println(head.getText());
		Thread.sleep(2000);
		System.out.println("Driver launched");
		driver.findElement(By.id("twotabsearchtextbox")).click();
		Thread.sleep(2000);
		Robot r= new Robot();
		r.keyPress(KeyEvent.VK_M);
		r.keyRelease(KeyEvent.VK_M);
		Thread.sleep(2000);
		WebElement cl = driver.findElement(By.xpath("//div[@class=\"autocomplete-results-container\"]//descendant::span[text()='acbook']"));
		cl.click();
		Thread.sleep(2000);
		WebElement sc = driver.findElement(By.xpath("//span[text()='Amegon Renewed MacBook Air 13-inch M2 chip, 8GB RAM & 256GB SSD, USB-C to MagSafe 3 Cable, 67W USB-C Power Adapter, Starlight Color, Z15Y000ZR']"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView;",sc );
		sc.click();
		Thread.sleep(2000);
		Set<String> win1 = driver.getWindowHandles();
		//Set<String> win1 = driver.getWindowHandle();
		for (String win : win1)
		{
			driver.switchTo().window(win);
		}
		System.out.println("add to cart");
		WebElement sc2 = driver.findElement(By.xpath("//div[@id=\"desktop_qualifiedBuyBox\"]//descendant::input[@name=\"submit.buy-now\"]"));
		JavascriptExecutor js1=(JavascriptExecutor)driver;
		js1.executeScript("arguments[0].scrollIntoView();", sc2);
		sc2.click();
	}

}
