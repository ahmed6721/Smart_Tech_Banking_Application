package com.selenum.page_object_module;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Selenum_Page_Object_Module {
	
	public Selenum_Page_Object_Module(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//*[@id='username']")
	private WebElement user;
	@FindBy(xpath="//*[@id='password']")
	private WebElement password;
	@FindBy(xpath="//*[@type='submit']")
	private WebElement login;
	@FindBy(xpath="//*[@id='logoutButton']")
	private WebElement logout;
	
	public WebElement getUser() {
		return user;
	}
	public WebElement getPassword() {
		return password;
	}
	public WebElement getLogin() {
		return login;
	}
	public WebElement getLogout() {
		return logout;
	}
	

}
