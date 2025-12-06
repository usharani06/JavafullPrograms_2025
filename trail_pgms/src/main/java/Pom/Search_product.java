package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Search_product 
{
	WebDriver driver;

	
	@FindBy(xpath="(//input[@type=\"text\"])[2]")private  WebElement search;
	@FindBy(xpath="(//input[@type=\"text\"])[2]") private WebElement value;
	@FindBy(xpath="//*[@class=\\\"QuickSearch___StyledMenuItem-sc-rtz2vl-4 ibNDA-d\\\"]//descendant::span") private WebElement dropvalue;
	@FindBy(xpath="//span[text()=' (Loose)']")private WebElement dropclick;
	//@FindBy()

	public WebElement getDropclick() {
		return dropclick;
	}


	public WebElement getDropvalue() {
		return dropvalue;
	}


	public WebElement getValue() {
		return value;
	}


	public WebDriver getDriver() {
		return driver;
	}

	public Search_product(WebDriver driver2) 
	{
		// TODO Auto-generated constructor stub
		this.driver=driver2;
		PageFactory.initElements(driver2, this);
	}

	

	public WebElement getSearch() {
		return search;
	}




	
}
