package tests;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.time.Duration;
public class Annotations2 {

	    WebDriver driver;

	    @BeforeSuite
	    public void beforeSuite() {
	        System.out.println("@BeforeSuite - runs once before all tests in the suite");
	       
	    }

	    @BeforeTest
	    public void beforeTest() {
	        System.out.println("@BeforeTest - runs once before this <test> tag's classes run");
	    }

	    @BeforeClass
	    public void beforeClass() {
	        System.out.println("@BeforeClass - runs once before any @Test in this class");
	        
	    }

	    @BeforeMethod
	    public void beforeMethod() {
	        System.out.println("@BeforeMethod - runs before each @Test method (fresh browser)");
	        driver = new ChromeDriver();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.manage().window().maximize();
	    }

	    @Test
	    public void searchOnGoogle() {
	        System.out.println("@Test - opening google.com and performing search");

	        driver.get("https://www.google.com");

	        WebElement searchBox = driver.findElement(By.name("q"));
	        searchBox.sendKeys("Automation tsting ..........");
	    //    searchBox.submit();

	        System.out.println("Page title after search: " + driver.getTitle());
	    }

	    @AfterMethod
	    public void afterMethod() {
	        System.out.println("@AfterMethod - closing browser after each @Test method");
	        if (driver != null) {
	            driver.quit();
	        }
	    }

	    @AfterClass
	    public void afterClass() {
	        System.out.println("@AfterClass - runs once after all @Test methods in this class");
	    }

	    @AfterTest
	    public void afterTest() {
	        System.out.println("@AfterTest - runs once after this <test> tag's classes finish");
	    }

	    @AfterSuite
	    public void afterSuite() {
	        System.out.println("@AfterSuite - runs once after all tests in the suite");
	    }
	}


