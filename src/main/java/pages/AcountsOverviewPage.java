package pages;
import static common.FrameWorkCommon.driver;

import org.openqa.selenium.By;

public class AcountsOverviewPage {
	public static By txt_acountoverview=By.xpath("//h1[normalize-space()='Accountns Overview']");
	
	public static boolean checkAcountOverviewText() {
		boolean result=driver.findElement(AcountsOverviewPage.txt_acountoverview).isDisplayed();
		return result;
	}

}
