package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import locators.AcountsOverviewLocators;
import locators.LoginLocators;

public class TestSuite1 {

	@Test
	public void test1() {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://parabank.parasoft.com/parabank/register.htm");

		driver.findElement(LoginLocators.edit_username).sendKeys("ajit123");
		driver.findElement(LoginLocators.edit_password).sendKeys("ajit123");
		driver.findElement(LoginLocators.btn_login).click();

		if (driver.findElement(AcountsOverviewLocators.txt_view).isDisplayed()) {
			System.out.println("passed");

		} else {
			System.out.println("failed");
		}

	}
}