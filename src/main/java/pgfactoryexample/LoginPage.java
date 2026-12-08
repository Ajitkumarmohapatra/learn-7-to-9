package pgfactoryexample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	
	public LoginPage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@name='username']")
	WebElement edit_username;
	
	@FindBy(xpath="//input[@name='password']")
	WebElement edit_password;
	
	@FindBy(xpath="//input[@value='Log In']")
	WebElement btn_login;
	
	
	public void editUsername() {
		edit_username.sendKeys("user1");
	}
	
	public void enterPassword() {
		edit_password.sendKeys("user1");
	}
	
	public void submit() {
		btn_login.click();
	}

}
