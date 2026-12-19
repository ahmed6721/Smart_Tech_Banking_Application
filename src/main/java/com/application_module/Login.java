package com.application_module;




import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;

import com.driver_manager.BaseConfig;
import com.driver_manager.DriverManager;
import com.selenum.page_object_module.SeleniumPageObjectModel;



public class Login {
	
	// Basic Selenium login code
		public WebDriver getLogin()  {
			WebDriver driver =DriverManager.getBrowser("Edge");//1
			driver.manage().window().maximize();

			driver.get(BaseConfig.getconfig("URL"));//2
			
			//SeleniumPageObjectModel pom = new SeleniumPageObjectModel(driver);
			//3
			new SeleniumPageObjectModel(driver).getUser().sendKeys(BaseConfig.getconfig("USER_NAME"));
			new SeleniumPageObjectModel(driver).getPassword().sendKeys(BaseConfig.getconfig("PASSWORD"));
			new SeleniumPageObjectModel(driver).getLogin().click();
			//4
			boolean logOutBtnIsDisplayed = new SeleniumPageObjectModel(driver).getLogOut().isDisplayed();

			SoftAssert sa = new SoftAssert();
			sa.assertEquals(logOutBtnIsDisplayed, logOutBtnIsDisplayed);
			sa.assertAll();

			//driver.quit();
			return driver;
		}

	}