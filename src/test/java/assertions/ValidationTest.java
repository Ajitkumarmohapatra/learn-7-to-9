package assertions;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ValidationTest
{
    @Test
    public void validateHomePage() throws InterruptedException
    {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://parabank.parasoft.com/parabank/index.htm;jsessionid=37C3597539A0AF4D7657BFE600774B3F");
        
        WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(10));

        // Title Validation
        String actualTitle = driver.getTitle();

        Assert.assertEquals(actualTitle,"ParaBank | Welcome | Online Banking");

        // Username Textbox
        WebElement username =wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));

        Assert.assertTrue(username.isDisplayed());
        Assert.assertTrue(username.isEnabled());
        
        WebElement password =wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));

        Assert.assertTrue(password.isDisplayed());

        WebElement loginBtn =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@value='Log In']")));

        Assert.assertTrue(loginBtn.isDisplayed());

       
        WebElement register =driver.findElement(By.linkText("Register"));

        Assert.assertTrue(register.isDisplayed());
        System.out.println(" Register Link is showing");

        
        WebElement forgot =driver.findElement(By.linkText("Forgot login info?"));
        System.out.println("forgot login info is passed ");

        Assert.assertTrue(forgot.isDisplayed());

        
        Assert.assertTrue(driver.findElement(
        By.xpath("//li[@class='Solutions']")).isDisplayed());
        System.out.println("solution link is showing .");
        
        Assert.assertTrue(driver.findElement(By.linkText("About Us")).isDisplayed());

        Assert.assertTrue(driver.findElement( By.linkText("Services")).isDisplayed());

        Assert.assertTrue(driver.findElement(By.linkText("Products")).isDisplayed());

        Assert.assertTrue(driver.findElement(By.linkText("Locations")).isDisplayed());

        // ATM Services Validation
        Assert.assertTrue(driver.getPageSource().contains("Withdraw Funds"));

        Assert.assertTrue(driver.getPageSource().contains("Transfer Funds"));

        Assert.assertTrue(driver.getPageSource().contains("Check Balances"));

        // Online Services Validation
        Assert.assertTrue(driver.getPageSource().contains("Bill Pay"));

        Assert.assertTrue(driver.getPageSource().contains("Account History"));

        // Footer Validation
        Assert.assertTrue(driver.findElement(By.linkText("Home")).isDisplayed());

        Assert.assertTrue(driver.findElement(By.linkText("Contact Us")).isDisplayed());

        // Login Test
        username.sendKeys("chik123@");
        password.sendKeys("chik123@");

        loginBtn.click();

        Thread.sleep(3000);

        // Validate login success
        Assert.assertTrue(driver.getCurrentUrl().contains("overview"));

        driver.quit();
    }
}