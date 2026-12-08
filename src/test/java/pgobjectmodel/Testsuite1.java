package pgobjectmodel;
import static common.FrameWorkCommon.driver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.AcountsOverviewPage;
import pages.LoginPage;
public class Testsuite1 {
	
	@Test
	public void test1() {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://parabank.parasoft.com/parabank/register.htm");
		LoginPage.userName();
		LoginPage.enterPassword();
		LoginPage.submit();
		if(AcountsOverviewPage.checkAcountOverviewText()) {
			System.out.println("passed ........... ");
		}else {
			System.out.println("failed..........");
		}
		
		driver.quit();
	}
}
