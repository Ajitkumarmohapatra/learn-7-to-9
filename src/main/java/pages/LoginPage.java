package pages;
import static common.FrameWorkCommon.driver;

import org.openqa.selenium.By;

public class LoginPage {
	
	public static By edit_username=By.xpath("//input[@name='username']");
	public static By edit_password=By.xpath("//input[@name='password']");
	public static By btn_login=By.xpath("//input[@value='Log In']");
	
	public static void userName() {
		driver.findElement(LoginPage.edit_username).sendKeys("f1");
	}
	public static void enterPassword() {
		driver.findElement(LoginPage.edit_password).sendKeys("f1");
	}
	public static void submit() {
		driver.findElement(LoginPage.btn_login).click();
	}
}
