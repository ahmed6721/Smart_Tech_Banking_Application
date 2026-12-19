package com.cucumber.sepdef;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.asserts.SoftAssert;

import com.driver_manager.BaseConfig;
import com.driver_manager.DriverManager;
import com.selenum.page_object_module.SeleniumPageObjectModel;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Step_Def {
	
	
	
	@After
	public void closeBrowserAfterScenario() {

	    if (driver != null) {
	        driver.quit();
	        driver = null;

	        //System.out.println("Browser closed after scenario");
	    }
	}
	WebDriver driver;
	@Given("Open the browser")
	public void open_the_browser() {
		 driver = DriverManager.getBrowser("edge");//1
		driver.manage().window().maximize();
  
	    
	}
	@Given("Go to application")
	public void go_to_application() {
	   
		driver.get(BaseConfig.getconfig("URL"));//2
	}
	
	@When("put user {string}")//USER_Valid
	public void put_user(String user) {//feature value = parameter(user=USER_Valid)
		
		new SeleniumPageObjectModel(driver).getUser().sendKeys(BaseConfig.getconfig(user));
	    
	}
	@When("put password {string}")
	public void put_password(String password) {
		
		new SeleniumPageObjectModel(driver).getPassword().sendKeys(BaseConfig.getconfig(password));
	    
	}
	@When("click login btn")
	public void click_login_btn() {
		new SeleniumPageObjectModel(driver).getLogin().click();
	    
	}
	@Then("user able to validate login success or fail based on {string} and {string}")
	public void user_able_to_validate_login_success_or_fail(String user, String pass) {
		SoftAssert sa = new SoftAssert();
		if(user.contains("Valid") && pass.contains("Valid")) {// logout display
			boolean logOutBtnIsDisplayed = new SeleniumPageObjectModel(driver).getLogOut().isDisplayed();

			
			sa.assertEquals(logOutBtnIsDisplayed, true);
		}else {//invalid or null = alert box  = user or pass wrong
			Alert obj = driver.switchTo().alert();
			String alertText =obj.getText();
			obj.accept();//click ok btn
			sa.assertEquals(alertText, "Invalid username or password");

		}
		
		sa.assertAll();
	}
	
	

@Given("Open browser")
public void open_browser() {
    
	open_the_browser();
}

@When("Need Login with valid credential {string} and {string}")
public void need_login_with_valid_credential(String user, String pass) {
	
	put_user(user);
	put_password(pass);
	click_login_btn();
	user_able_to_validate_login_success_or_fail(user, pass);
    
}

@When("Go to Account page")
public void go_to_account_page() {
    
	new SeleniumPageObjectModel(driver).getAccountBtn().click();  
}

@Then("Table display or not")
public void table_display_or_not() {
    

	    List<WebElement> rows =
	            new SeleniumPageObjectModel(driver).getAccountRows();

	    SoftAssert sa = new SoftAssert();

	    sa.assertTrue(rows.size() > 0, "Account table is not displayed");

	   // System.out.println("PASS: Account table is displayed");

	    sa.assertAll();
	
}


@Then("Validate test data match with {string},{string},{string}")
public void validate_test_data_match_with(String string, String string2, String string3) {

    List<WebElement> rows = new SeleniumPageObjectModel(driver).getAccountRows();

    SoftAssert sa = new SoftAssert();

    boolean dataMatch = false;

    for (int i = 0; i < rows.size(); i++) {

        List<WebElement> columns = new SeleniumPageObjectModel(driver).getAccountColumns(rows.get(i));

        if (columns.size() >= 3) {

            String accountNumber = columns.get(0).getText().trim();
            String accountType = columns.get(1).getText().trim();
            String balance = columns.get(2).getText().trim();

            if (accountNumber.equals(string.trim())
                    && accountType.equals(string2.trim())
                    && balance.equals(string3.trim())) {

                dataMatch = true;
                break;
            }
        }
    }

    sa.assertEquals(dataMatch, true, "Account data does not match");

    sa.assertAll();
}


@Then("Validate test data not match with {string},{string},{string}")
public void validate_test_data_not_match_with(String string, String string2, String string3) {

    List<WebElement> rows = new SeleniumPageObjectModel(driver).getAccountRows();

    SoftAssert sa = new SoftAssert();

    boolean dataMatch = false;

    for (int i = 0; i < rows.size(); i++) {

        List<WebElement> columns = new SeleniumPageObjectModel(driver).getAccountColumns(rows.get(i));

        if (columns.size() >= 3) {

            String accountNumber = columns.get(0).getText().trim();
            String accountType = columns.get(1).getText().trim();
            String balance = columns.get(2).getText().trim();

            if (accountNumber.equals(string.trim())
                    && accountType.equals(string2.trim())
                    && balance.equals(string3.trim())) {

                dataMatch = true;
                break;
            }
        }
    }

    sa.assertEquals(dataMatch, false, "Unexpected account data found");

    sa.assertAll();
}


@Then("Detail staement display or not")
public void detail_staement_display_or_not() {

    List<WebElement> detailStatment = new SeleniumPageObjectModel(driver).getDetailStatment();

    SoftAssert sa = new SoftAssert();

    System.out.println("Details Statement Count = " + detailStatment.size());

    sa.assertTrue(detailStatment.size() > 0, "Details statements are not displayed");

    sa.assertAll();
}


@Then("Validate data match with {string},{string}")
public void validate_data_match_with(String string, String string2) {

	

	    List<WebElement> detailStatment =
	            new SeleniumPageObjectModel(driver).getDetailStatment();

	    int totalincome = 0;
	    int totalexpences = 0;

	    for (int i = 0; i < detailStatment.size(); i++) {

	        String eachlineText = detailStatment.get(i).getText();
	        String onlyValue = eachlineText.split("=")[1].trim();

	        if (onlyValue.contains("-")) {
	            totalexpences += Integer.parseInt(onlyValue.replaceAll("\\W", ""));
	        } else {
	            totalincome += Integer.parseInt(onlyValue.replaceAll("\\W", ""));
	        }
	    }

	    SoftAssert sa = new SoftAssert();

	    sa.assertEquals(totalincome, Integer.parseInt(string));
	    sa.assertEquals(totalexpences, Integer.parseInt(string2));

	    System.out.println("========== POSITIVE VALIDATION ==========");
	    System.out.println("Expected Income = " + string);
	    System.out.println("Actual Income = " + totalincome);
	    System.out.println("Expected Expenses = " + string2);
	    System.out.println("Actual Expenses = " + totalexpences);
	    System.out.println("PASS: Income and Expenses match");

	    sa.assertAll();
	}



@Then("Validate data not match with {string},{string}")
public void validate_data_not_match_with(String string, String string2) {

	

	    List<WebElement> detailStatment =
	            new SeleniumPageObjectModel(driver).getDetailStatment();

	    int totalincome = 0;
	    int totalexpences = 0;

	    for (int i = 0; i < detailStatment.size(); i++) {

	        String eachlineText = detailStatment.get(i).getText();
	        String onlyValue = eachlineText.split("=")[1].trim();

	        if (onlyValue.contains("-")) {
	            totalexpences += Integer.parseInt(onlyValue.replaceAll("\\W", ""));
	        } else {
	            totalincome += Integer.parseInt(onlyValue.replaceAll("\\W", ""));
	        }
	    }

	    SoftAssert sa = new SoftAssert();

	    sa.assertNotEquals(totalincome, Integer.parseInt(string));
	    sa.assertNotEquals(totalexpences, Integer.parseInt(string2));

	    System.out.println("========== NEGATIVE VALIDATION ==========");
	    System.out.println("Expected Income (wrong data) = " + string);
	    System.out.println("Actual Income = " + totalincome);
	    System.out.println("Expected Expenses (wrong data) = " + string2);
	    System.out.println("Actual Expenses = " + totalexpences);
	    System.out.println("PASS: Incorrect Income and Expenses were rejected");

	    sa.assertAll();
	}
@Then("Validate monthly statement {string},{string},{string}")
public void validate_monthly_statement(String month, String year, String amount) {

	

	    List<WebElement> statements =
	            new SeleniumPageObjectModel(driver).getMonthlyStatements();

	    String expected = month + " " + year + " - Balance = $" + amount;

	    String actualStatement = "Not Found";
	    String actualMonth = "Not Found";
	    String actualYear = "Not Found";
	    String actualAmount = "Not Found";

	    boolean dataMatch = false;

	    for (int i = 0; i < statements.size(); i++) {

	        String actual = statements.get(i).getText().trim();

	        if (actual.startsWith(month + " " + year + " - Balance = $")) {

	            actualStatement = actual;
	            actualMonth = month;
	            actualYear = year;
	            actualAmount = actual.substring(actual.lastIndexOf("$") + 1);

	            if (actual.equals(expected)) {
	                dataMatch = true;
	            }

	            break;
	        }
	    }

	    SoftAssert sa = new SoftAssert();

	    sa.assertTrue(dataMatch, "Monthly statement data does not match");

	    System.out.println("========== MONTHLY POSITIVE VALIDATION ==========");
	    System.out.println("Expected Month = " + month);
	    System.out.println("Actual Month = " + actualMonth);
	    System.out.println("Expected Year = " + year);
	    System.out.println("Actual Year = " + actualYear);
	    System.out.println("Expected Amount = $" + amount);
	    System.out.println("Actual Amount = $" + actualAmount);

	    sa.assertAll();

	    System.out.println("PASS: Monthly Statement matches");
	}


@Then("Validate monthly statement not match {string},{string},{string}")
public void validate_monthly_statement_not_match(String month, String year, String amount) {
	

	    List<WebElement> statements =
	            new SeleniumPageObjectModel(driver).getMonthlyStatements();

	    String expected = month + " " + year + " - Balance = $" + amount;

	    String actualStatement = "Not Found";
	    String actualMonth = "Not Found";
	    String actualYear = "Not Found";
	    String actualAmount = "Not Found";

	    boolean dataMatch = false;

	    for (int i = 0; i < statements.size(); i++) {

	        String actual = statements.get(i).getText().trim();

	        if (actual.startsWith(month + " " + year + " - Balance = $")) {

	            actualStatement = actual;
	            actualMonth = month;
	            actualYear = year;
	            actualAmount = actual.substring(actual.lastIndexOf("$") + 1);

	            if (actual.equals(expected)) {
	                dataMatch = true;
	            }

	            break;
	        }
	    }

	    SoftAssert sa = new SoftAssert();

	    sa.assertFalse(dataMatch, "Incorrect monthly statement was found");

	    System.out.println("========== MONTHLY NEGATIVE VALIDATION ==========");
	    System.out.println("Expected Month = " + month);
	    System.out.println("Actual Month = " + actualMonth);
	    System.out.println("Expected Year = " + year);
	    System.out.println("Actual Year = " + actualYear);
	    System.out.println("Expected Wrong Amount = $" + amount);
	    System.out.println("Actual Amount = $" + actualAmount);

	    sa.assertAll();

	    System.out.println("PASS: Incorrect Monthly Statement Rejected");
	
}
@Then("Validate yearly statement {string},{string}")
public void validate_yearly_statement(String year, String amount) {


	    List<WebElement> statements =
	            new SeleniumPageObjectModel(driver).getYearlyStatements();

	    String expected = year + " - Balance = $" + amount;

	    String actualStatement = "Not Found";
	    String actualYear = "Not Found";
	    String actualAmount = "Not Found";

	    boolean dataMatch = false;

	    for (int i = 0; i < statements.size(); i++) {

	        String actual = statements.get(i).getText().trim();

	        if (actual.startsWith(year + " - Balance = $")) {

	            actualStatement = actual;
	            actualYear = year;
	            actualAmount = actual.substring(actual.lastIndexOf("$") + 1);

	            if (actual.equals(expected)) {
	                dataMatch = true;
	            }

	            break;
	        }
	    }

	    SoftAssert sa = new SoftAssert();

	    sa.assertTrue(dataMatch, "Yearly statement data does not match");

	    System.out.println("========== YEARLY POSITIVE VALIDATION ==========");
	    System.out.println("Expected Year = " + year);
	    System.out.println("Actual Year = " + actualYear);
	    System.out.println("Expected Amount = $" + amount);
	    System.out.println("Actual Amount = $" + actualAmount);

	    sa.assertAll();

	    System.out.println("PASS: Yearly Statement matches");
	
}

@Then("Validate yearly statement not match {string},{string}")
public void validate_yearly_statement_not_match(String year, String amount) {

	    List<WebElement> statements =
	            new SeleniumPageObjectModel(driver).getYearlyStatements();

	    String expected = year + " - Balance = $" + amount;

	    String actualStatement = "Not Found";
	    String actualYear = "Not Found";
	    String actualAmount = "Not Found";

	    boolean dataMatch = false;

	    for (int i = 0; i < statements.size(); i++) {

	        String actual = statements.get(i).getText().trim();

	        if (actual.startsWith(year + " - Balance = $")) {

	            actualStatement = actual;
	            actualYear = year;
	            actualAmount = actual.substring(actual.lastIndexOf("$") + 1);

	            if (actual.equals(expected)) {
	                dataMatch = true;
	            }

	            break;
	        }
	    }

	    SoftAssert sa = new SoftAssert();

	    sa.assertFalse(dataMatch, "Incorrect yearly statement was found");

	    System.out.println("========== YEARLY NEGATIVE VALIDATION ==========");
	    System.out.println("Expected Year = " + year);
	    System.out.println("Actual Year = " + actualYear);
	    System.out.println("Expected Wrong Amount = $" + amount);
	    System.out.println("Actual Amount = $" + actualAmount);

	    sa.assertAll();

	    System.out.println("PASS: Incorrect Yearly Statement Rejected");
	
}
	

}
