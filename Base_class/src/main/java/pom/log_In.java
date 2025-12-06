package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import net.bytebuddy.implementation.bind.annotation.FieldProxy;

public class log_In {

	
	
		 WebDriver driver;
		 @FindBy(id="APjFqb") private WebElement search;
		
		 public log_In(WebDriver driver2) {
			 this.driver=driver2;
			 PageFactory.initElements(driver2, this);
			 
		}

		public WebElement getSearch() 
		 {
			return search;
		}
		 
		 
	}


