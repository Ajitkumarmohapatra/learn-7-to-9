package oprepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import locators.AcountsOverviewLocators;
import locators.LoginLocators;
import locators.Register_locators;

public class Oprepositoryclass {

	public WebDriver driver;
	
	
	@BeforeSuite
	public void setup() {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://parabank.parasoft.com/parabank/register.htm");
		driver.manage().window().maximize();
	}

	@Test(priority=1)
	public void register() throws Exception {
		
		
		driver.findElement(Register_locators.register_link).click();
		
		driver.findElement(Register_locators.firstname).sendKeys("ms962wde");
		driver.findElement(Register_locators.lastname).sendKeys("ms962");
		driver.findElement(Register_locators.address).sendKeys("test0707");
		driver.findElement(Register_locators.city).sendKeys("test0707");
		driver.findElement(Register_locators.state).sendKeys("test0707");
		driver.findElement(Register_locators.zipcode).sendKeys("test0707");
		driver.findElement(Register_locators.phone).sendKeys("test0707");
		driver.findElement(Register_locators.number).sendKeys("test0707");
		driver.findElement(Register_locators.username).sendKeys("asde23");
		driver.findElement(Register_locators.password).sendKeys("asde23fg");
		driver.findElement(Register_locators.confirm_pass).sendKeys("asde23fg");
		driver.findElement(Register_locators.register_btn).click();
		
		Thread.sleep(5000);
		
	//	driver.switchTo().alert().accept();
		
		
		
	}
	
	@Test(priority=2)
	public void signOut() {
		driver.findElement(Register_locators.logOut).click();	
	}
	
	@Test(priority=3)
	public void test1() throws Exception {
		
			
	//	driver.get("https://parabank.parasoft.com/parabank/register.htm");

		driver.findElement(LoginLocators.edit_username).sendKeys("asde23");

		driver.findElement(LoginLocators.edit_password).sendKeys("asde23fg");

		driver.findElement(LoginLocators.btn_login).click();
		
		Thread.sleep(5000);

		if (driver.findElement(AcountsOverviewLocators.txt_view).isDisplayed()) {
			System.out.println("passed");

		} else {
			System.out.println("failed");
		}
	}

	@AfterTest
	public void tdown() {
		driver.close();
	}
}
