package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dependsongroups {
public WebDriver driver;
	
	@BeforeTest //(groups="google")  
	public void setUp() {
		WebDriverManager.chromedriver().setup();
		 driver = new ChromeDriver();
		driver.get("https://www.google.com/");
	}
	
	@Test(groups="google")
	public void putDetail() {
		driver.findElement(By.id("APjFqb")).sendKeys("selenium");
	}
	@Test(dependsOnGroups = "google")
	public void submit() {
		driver.findElement(By.id("APjFqb")).submit();
	}
	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
