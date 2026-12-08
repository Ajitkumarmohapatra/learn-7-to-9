package tests;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DataProvider1 {

    public WebDriver driver;

    // supplies test data — one row per test run
    @DataProvider(name = "searchData")
    public Object[][] getData() {

        Object[][] data = {
                {"Selenium"},
                {"TestNG"},
                {"Java"}
        };
        return data;
    }
    //  test runs once for EACH row returned by getData()
    @Test(dataProvider = "searchData")
    public void searchTest(String word) {
    		WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.google.com");
        driver.findElement(By.name("q")).sendKeys(word);
        driver.findElement(By.name("q")).submit();
        System.out.println("Searched for: " + word);
        driver.quit();
    }
}
