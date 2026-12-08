package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionLogin {
	@Test
    public void verifyLogin() throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.get("https://parabank.parasoft.com/parabank/overview.htm");
        Thread.sleep(3000);

        driver.findElement(By.xpath("//input[@name='username']")).sendKeys("chik123");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("chik123");
        driver.findElement(By.xpath("//input[@value='Log In']")).click();

        String actualText =
                driver.findElement(By.xpath("//h1[normalize-space()='Accounts Overview']")).getText();

        String expectedText = "Accounts Overview";

        Assert.assertEquals(actualText, expectedText);

        System.out.println("Login Successful");

        driver.quit();
    }

}
