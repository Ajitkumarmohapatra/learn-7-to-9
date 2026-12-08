package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class alwaysruncode {
	
		public WebDriver driver;
		
		 @Test
		    public void openGoogle() {
		        driver = new ChromeDriver();
		        driver.get("https://www.google.com");
		        System.out.println("Google opened");
		    }

		    @Test(dependsOnMethods = "openGoogle")
		    public void search() {
		        System.out.println("Searching...");

   // Force error (wrong locator to simulate failure) bcz i am puting wrong id value
		        driver.findElement(By.id("bbb")).sendKeys("Selenium");
		    }

		    @Test(dependsOnMethods = "search", alwaysRun = true)
		    public void closeBrowser() {
		        System.out.println("Closing browser");
		        driver.quit();
}
}
