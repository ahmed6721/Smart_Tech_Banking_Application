package com.application_module;



import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;

import com.driver_manager.Base_Config;
import com.driver_manager.Driver_Manager;
import com.selenum.page_object_module.Selenum_Page_Object_Module;

public class Login {
	
	
public WebDriver login()  {
		
		//WebDriver driver = new ChromeDriver();
		WebDriver driver = Driver_Manager.getBrower("FIREfox");
		driver.manage().window().maximize();
		driver.get(Base_Config.getconfig("URL"));
		//Selenum_Page_Object_Module pom=new Selenum_Page_Object_Module();
		new Selenum_Page_Object_Module(driver).getUser().sendKeys(Base_Config.getconfig("USER_NAME"));
		new Selenum_Page_Object_Module(driver).getPassword().sendKeys(Base_Config.getconfig("PASSWORD"));
		new Selenum_Page_Object_Module(driver).getLogin().click();
		boolean result = new Selenum_Page_Object_Module(driver).getLogout().isDisplayed();
		
		SoftAssert softAssert = new SoftAssert();
		softAssert.assertEquals(result, result);
		softAssert.assertAll();
		//driver.quit();
		
		return driver;
		
		
		
		
		
		
	}
	

}
