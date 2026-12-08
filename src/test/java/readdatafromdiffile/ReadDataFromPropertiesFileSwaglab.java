package readdatafromdiffile;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class ReadDataFromPropertiesFileSwaglab {
	public WebDriver driver;
	@Test
	public void loginTest() throws Exception {

	    String path ="D:\\ClasssRoom-Testing\\batch07to09pm\\src\\main\\resources\\config\\swaglab.properties";
	    
	    WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(20));

	    Properties prop = new Properties(); // to read key and value pair data 
	   
	//    File f= new File(path);
	    FileInputStream fi = new FileInputStream(path); // open the actual prooperties file 

	    prop.load(fi);
// read and fill the prop obj 
	    String url = prop.getProperty("url"); // return the value from properties file .
	    String username = prop.getProperty("username");
	    String password = prop.getProperty("password");

	     driver = new ChromeDriver();

	    driver.manage().window().maximize();

	    driver.get(url);

	    driver.findElement(By.id("user-name")).sendKeys(username);

	    driver.findElement(By.id("password")).sendKeys(password);

	    driver.findElement(By.id("login-button")).click();
	    
	    Thread.sleep(5000);

	    
	}
	@Test
	public void orangeHrm() throws Exception {
String path1 ="D:\\ClasssRoom-Testing\\batch07to09pm\\src\\main\\resources\\config\\swaglab.properties";
	    
	    WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(20));

	    Properties prop = new Properties(); // to read key and value pair data 
	   
	    File f= new File(path1);
	    FileInputStream fi1 = new FileInputStream(path1); // open the actual prooperties file 

	    prop.load(fi1);
// read and fill the prop obj 
		  String url2=prop.getProperty("url2");
		    String username2 = prop.getProperty("orusername");
		    String password2 = prop.getProperty("orpswrd");
		    
		    driver.get(url2);
		    
		    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']"))).sendKeys(username2);

		    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='password']"))).sendKeys(password2);
		    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Login']"))).click();
		    Thread.sleep(5000);
		    
	}
	
	@AfterTest
	public void terminate() {
		driver.quit();
	}
	

}
