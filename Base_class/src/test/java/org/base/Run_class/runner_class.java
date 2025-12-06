package org.base.Run_class;

import org.base.Base_class.base_class;
import org.openqa.selenium.WebDriver;

import pom.log_In;

public class runner_class extends base_class {
	
	public static WebDriver driver=base_class.driver_Launch("chrome");
	log_In login= new log_In(driver);
	
	public static void main(String[] args) 
	{
			url_launch("https://www.google.com/search?q=goo&oq=goo&gs_lcrp=EgZjaHJvbWUyBggAEEUYOTIGCAEQRRg8MgYIAhBFGDsyBggDEEUYQTIGCAQQRRg8MgYIBRBFGEEyBggGEEUYQdIBCjEzMzM5ajBqMTWoAgCwAgA&sourceid=chrome&ie=UTF-8#ip=1");
		

	}

}
