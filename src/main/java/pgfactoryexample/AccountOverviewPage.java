package pgfactoryexample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountOverviewPage {

	WebDriver driver;

	public AccountOverviewPage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//h1[normalize-space()='Accountns Overview']")
	WebElement txt_acountoverview;
	
	public boolean checkAcountOverviePage() {
		boolean result=txt_acountoverview.isDisplayed();
		return result;
	}

}
