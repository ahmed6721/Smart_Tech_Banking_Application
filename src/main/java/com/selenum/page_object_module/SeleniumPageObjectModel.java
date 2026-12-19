package com.selenum.page_object_module;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SeleniumPageObjectModel {

	WebDriver driver;
	public  SeleniumPageObjectModel(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	//Login page
	@FindBy(xpath="//*[@id='username']")
	private WebElement user;//1
	@FindBy(xpath="//*[@id='password']")
	private WebElement password;
	@FindBy(xpath="//*[@type='submit']")
	private WebElement login;
	//logOut page
	@FindBy(xpath="//*[@id='logoutButton']")
	private WebElement logOut;
	
	//Account btn
	@FindBy(xpath="//*[@id='accountButton']")
	private WebElement accountBtn;
	
	//Account table
	
	
	@FindBy(xpath = "//table/tbody/tr")
	private List<WebElement> accountRows;

	@FindBy(xpath = "//*[@id='Details_Statements']/li")
	private List<WebElement> detailStatment;

	public List<WebElement> getAccountRows() {
	    return accountRows;
	}

	public List<WebElement> getAccountColumns(WebElement row) {
	    return row.findElements(By.xpath(".//td"));
	}

	public List<WebElement> getDetailStatment() {
	    return detailStatment;
	}
	
	// Monthly Statements
	@FindBy(xpath = "//*[@id='Monthly_Statements']/li")
	private List<WebElement> monthlyStatements;

	// Yearly Statements
	@FindBy(xpath = "//*[@id='Yearly_Statements']/li")
	private List<WebElement> yearlyStatements;
	
	
	public WebElement getUser() {//
		return user;
	}
	public WebElement getPassword() {
		return password;
	}
	public WebElement getLogin() {
		return login;
	}
	public WebElement getLogOut() {
		return logOut;
	}
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getAccountBtn() {
		return accountBtn;
	}
	
	public List<WebElement> getMonthlyStatements() {
	    return monthlyStatements;
	}

	public List<WebElement> getYearlyStatements() {
	    return yearlyStatements;
	}
	
	
	
	
	
	
	
	

}