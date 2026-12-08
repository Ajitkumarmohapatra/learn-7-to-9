package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class dependsonMeth {
	public WebDriver driver;
	
	@Test
	public void setUp() {
		WebDriverManager.chromedriver().setup();
		 driver = new ChromeDriver();
		driver.get("https://www.google.com/");
	}
	
	@Test(dependsOnMethods = "setUp")
	public void putDetail() {
		driver.findElement(By.id("APjFqb")).sendKeys("selenium");
	}
	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
