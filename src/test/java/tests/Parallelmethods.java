package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Parallelmethods {
	public WebDriver driver;

    @Test
    public void test1() {
        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.get("https://www.google.com/");

        System.out.println("parallelMethods class test1 method is running.");
      //  driver.quit();
    }
    @Test
    public void test2() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://cleartrip.com/");
        System.out.println("parallelMethods class test2 method is running.");
      //  driver.quit();
    }
    
    @AfterMethod
    public void teardown() {
    	driver.quit();
    }
}