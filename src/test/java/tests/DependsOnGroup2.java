package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DependsOnGroup2 {

    WebDriver driver;

    @Test(groups = "setup", priority = 1)
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        driver.manage().window().maximize();
        System.out.println("Browser Launched");
    }

    @Test(groups = "registration", dependsOnGroups = "setup", priority = 2)
    public void register() {
        driver.findElement(By.linkText("Register")).click();
        System.out.println("Clicked Register");
    }

    @Test(groups = "registration", dependsOnGroups = "setup", priority = 3)
    public void putDetail() {

        driver.findElement(By.id("customer.firstName")).sendKeys("newuser1");
        driver.findElement(By.id("customer.lastName")).sendKeys("newuser1");
        driver.findElement(By.id("customer.address.street")).sendKeys("Mumbai");
        driver.findElement(By.id("customer.address.city")).sendKeys("Mumbai");
        driver.findElement(By.id("customer.address.state")).sendKeys("MH");
        driver.findElement(By.id("customer.address.zipCode")).sendKeys("400001");
        driver.findElement(By.id("customer.phoneNumber")).sendKeys("9876543210");
        driver.findElement(By.id("customer.ssn")).sendKeys("12345");
        driver.findElement(By.id("customer.username")).sendKeys("newuser1");
        driver.findElement(By.id("customer.password")).sendKeys("newuser1");
        driver.findElement(By.id("repeatedPassword")).sendKeys("newuser1");

        driver.findElement(By.xpath("//input[@value='Register']")).click();

        System.out.println("Registration Completed");
    }

    @Test(groups = "logout", dependsOnGroups = "registration", priority = 4)
    public void logOut() {
        driver.findElement(By.linkText("Log Out")).click();
        System.out.println("Logged Out");
    }

    @Test(groups = "login", dependsOnGroups = "logout", priority = 5)
    public void logIn() {

        driver.findElement(By.name("username")).sendKeys("newuser1");
        driver.findElement(By.name("password")).sendKeys("newuser1");

        driver.findElement(By.xpath("//input[@value='Log In']")).click();

        System.out.println("Logged In Successfully");

        driver.quit();
    }
}