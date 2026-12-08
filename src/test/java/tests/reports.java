package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import io.github.bonigarcia.wdm.WebDriverManager;

public class reports {
	public void test() {
		String path="";
		ExtentReports report = new ExtentReports(path);
		ExtentTest test = report.startTest("test1");
		test.log(LogStatus.INFO,"test started");
		WebDriverManager.chromedriver().setup();
		test.log(LogStatus.INFO,"driver setup successfully");
		WebDriver driver= new ChromeDriver();
		test.log(LogStatus.INFO,"Browswer launched");
		driver.get("");
		test.log(LogStatus.INFO,"google application invoked ");
		driver.manage().window().maximize();
		test.log(LogStatus.INFO,"maximized");
		if(driver.findElement(By.xpath("")).isDisplayed()) {
			System.out.println("passed");
			test.log(LogStatus.PASS,"user is in home page ");
		}else {
			System.out.println("failed");
			test.log(LogStatus.FAIL,"user not ale to access google  ");
		}
		driver.quit();
		test.log(LogStatus.INFO,"Browser closed");
		report.endTest(test);
		report.flush();
		report.close();
	//	new ChromeDriver().get(path);
	}
}
