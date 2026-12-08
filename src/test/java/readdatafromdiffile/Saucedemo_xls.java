package readdatafromdiffile;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import jxl.Sheet;
import jxl.Workbook;

public class Saucedemo_xls {

	WebDriver driver;

	@Test
	public  void set() throws Exception {

		String path = "D:\\ClasssRoom-Testing\\batch07to09pm\\src\\main\\resources\\data\\saucedemo.xls";

		Workbook workbook = Workbook.getWorkbook(new File(path));
		Sheet st = workbook.getSheet(0);

		int rows = st.getRows();

		for (int i = 1; i < rows; i++) {

			String username = st.getCell(0, i).getContents();
			String password = st.getCell(1, i).getContents();  // gets the text inside the row 

			System.out.println(username);
			System.out.println(password);

			driver = new ChromeDriver();

			driver.manage().window().maximize();

			driver.get("https://www.saucedemo.com/");

			driver.findElement(By.id("user-name")).sendKeys(username);
			driver.findElement(By.id("password")).sendKeys(password);
			driver.findElement(By.id("login-button")).click();

			Thread.sleep(2000);

			if (driver.getCurrentUrl().contains("inventory")) {
				System.out.println(username + " Login Successful "+password);
			} else {
				System.out.println(username + "Login Failed "+ password);
			}
		}

	}
	
	@AfterMethod
	public void tdown() {
		driver.close();
	}
}