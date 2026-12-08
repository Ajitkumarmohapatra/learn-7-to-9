package advancedexcel_test;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SauceDemo_Login {

	@Test
	public void loginTest() throws Exception {
		String path = "D:\\ClasssRoom-Testing\\batch07to09pm\\src\\main\\resources\\advanceexcel\\saucedemo_login.xlsx";

		File file = new File(path);

		FileInputStream fi = new FileInputStream(file);

		XSSFWorkbook workbook = new XSSFWorkbook(fi);

		XSSFSheet sheet = workbook.getSheetAt(0);
		
		// Total number of rows
        int totalRows = sheet.getPhysicalNumberOfRows();

	//	int rows = sheet.getLastRowNum();
		for (int i = 0; i < totalRows; i++) {
			XSSFRow row = sheet.getRow(i);
			String username = row.getCell(0).toString();
			String password = row.getCell(1).toString();

//			System.out.println(username);
//			System.out.println(password);
			WebDriver driver = new ChromeDriver();

			driver.manage().window().maximize();

			driver.get("https://www.saucedemo.com/");
			
			System.out.println("Executing for User: " + username);
			
			driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys(username);

			driver.findElement(By.xpath("//input[@id='password']")).sendKeys(password);

			driver.findElement(By.xpath("//input[@id='login-button']")).click();
			
			Thread.sleep(3000);
			driver.quit();
			
		}
		workbook.close();
		fi.close();
	}

}
