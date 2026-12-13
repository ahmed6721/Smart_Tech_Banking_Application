package com.application_module;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Monthly_Statements extends Account {
	
	public void getMonthly_Statements() {
		
		//Account account = new Monthly_Statements();
		//account.getAccount();
		
		List<WebElement> Months= driver.findElements(By.xpath("//*[@id='Monthly_Statements']"));
		for(int i=0;i<Months.size();i++)
		{
			String text = Months.get(i).getText();
			System.out.println(text);
		}
	}
	
	

}
