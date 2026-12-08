package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class counthowmanytimesruns {
	public WebDriver driver;
	
	@DataProvider(name="searchData") // provides data 
	public Object[][] getData() {
	    return new Object[][] {
	        {"Selenium"},
	        {"TestNG"},
	        {"Java"}
	    };
	}

	@Test(dataProvider="searchData") // give the data from from search data and put the value into 'word' .
	public void searchTest(String word) { // this a method  receives one value each time .

	   driver = new ChromeDriver();
	    driver.get("https://www.google.com");

	    driver.findElement(By.name("q")).sendKeys(word);
	    driver.findElement(By.name("q")).submit();

	   
	}
	
	 @AfterMethod
	    public void close() {
	    driver.quit();
	 }
}
