package pgfactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pgfactoryexample.AccountOverviewPage;
import pgfactoryexample.LoginPage;


public class TestSuite1 {
	WebDriver driver;
	
	@Test
	public void test1() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://parabank.parasoft.com/parabank/register.htm");

		LoginPage login = new LoginPage(driver);
		login.editUsername();
		login.enterPassword();
		login.submit();

		AccountOverviewPage aop = new AccountOverviewPage(driver);
		if (aop.checkAcountOverviePage()) {
			System.out.println("passed");
		} else {
			System.out.println("failed");
		}

	}
}
