package com.test.run;


	
	import io.cucumber.testng.AbstractTestNGCucumberTests;
	import io.cucumber.testng.CucumberOptions;

	@CucumberOptions(
	plugin = { "json:target/cucumber.json" }, // for report json
	features = { "./src/main/resources/Account.feature" }, // feature file path
	glue = { "com.cucumber.sepdef" }, 
	//tags = "@Regression", 
	dryRun = false, // check feature file good or not [true only before step def]
	//strict = true, // only after add step def[any step miss or not]
	monochrome = true//[easy to read feature in console when true- remove ? mark]
	)
	public class Runner_File  extends AbstractTestNGCucumberTests {
	



	}


