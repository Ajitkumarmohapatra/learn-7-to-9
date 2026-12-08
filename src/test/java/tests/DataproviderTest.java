package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DataproviderTest {
	WebDriver driver;
//in this class we have browser setup , test logic , close the browser methods 
    @BeforeMethod
    public void setUp() {
      
    	WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/"); 
    }

    @Test(dataProvider = "ajitexample", dataProviderClass = DataProviderExample.class)
    public void testLogin(String username, String password) {
        // Perform login test
        WebElement usernameField = driver.findElement(By.id("user-name")); // locating elements on webpage
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login-button"));

        usernameField.clear(); // Clear any existing text
        passwordField.clear(); // Clear any existing text

        usernameField.sendKeys(username);
        passwordField.sendKeys(password);
        loginButton.click();

        System.out.println("The Datadriven test executed successfully");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

}
