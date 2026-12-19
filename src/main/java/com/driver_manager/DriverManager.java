package com.driver_manager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;

public class DriverManager {
	
	 static WebDriver driver;
	
	public static WebDriver getBrowser(String browser) {
		
		if(browser.equalsIgnoreCase("Chrome")) {
			 driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("Firefox")) {
			 driver = new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
		}
		else if(browser.equalsIgnoreCase("Safari")) {
			 driver = new SafariDriver();
		}
		else if(browser.equalsIgnoreCase("IE")) {
			 driver = new InternetExplorerDriver();
		}
		
		
		
		return driver;
		
	}

	

}
