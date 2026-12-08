package tests;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AttachScreenShot {
	public WebDriver driver;
	@Test
	public void test() throws Exception  {
		String path="D:\\ClasssRoom-Testing\\batch07to09pm\\target\\";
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
			test.log(LogStatus.PASS,"user is in home page "+test.addScreenCapture(capptureScreenShot("google13")));
		}else {
			System.out.println("failed");
			test.log(LogStatus.FAIL,"user not ale to access google  ");
		}
}
	public String capptureScreenShot(String name) throws Exception {
		String path=""+name+".png";
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src,new File(path));
		return path;
	}
}