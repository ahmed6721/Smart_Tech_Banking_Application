package com.application_module;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Account extends Login {
	
	WebDriver driver;
	
	public void getAccount() {
		
		Login account = new Account();
		 driver = account.login();
		driver.findElement(By.xpath("//*[@id='accountButton']")).click();	
	}

	public void getAccount_Table() {
		
	List<WebElement> allrow =driver.findElements(By.xpath("//table/tbody/tr"));
	
	for(int i=0;i<allrow.size();i++)
	{
		List<WebElement> allcol =driver.findElements(By.xpath("//table/tbody/tr["+(i+1)+"]/td"));
		
		
		for(int j=0;j<allcol.size();j++)
		{
			String text = allcol.get(j).getText();
			if(j==0)
			{
				System.out.println("Account Number is : "+text);	
			}
			
			if(j==1)
			{
				System.out.println("Account Type is : "+text);	
			}
			if(j==2)
			{
				System.out.println("Account Balance is : "+text);	
			}
			
		}
	
	}
	
	}
}
