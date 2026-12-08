package tests;


	import org.testng.annotations.AfterClass;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.AfterSuite;
	import org.testng.annotations.BeforeClass;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.BeforeSuite;
	import org.testng.annotations.Test;

	public class Annotations {
		
	    @BeforeSuite
	    public void beforeSuite() {
	        System.out.println("Before Suite method");
	    }

	    @BeforeClass
	    public void beforeClass() {
	        System.out.println("Before Class method");
	    }

	    @BeforeMethod
	    public void beforeMethod() {
	        System.out.println("BeforeMethod run");
	    }

	    @Test
	    public void test1() {
	        System.out.println("Test Method 1");
	    }

	    @Test
	    public void test2() {
	        System.out.println("Test Method 2");
	    }
	    
	    @Test
	    public void test3() {
	        System.out.println("Test Method 3");
	    }

	    @AfterMethod
	    public void afterMethod() {
	        System.out.println("AfterMethod ");
	    }

	    @AfterClass
	    public void afterClass() {
	        System.out.println("AfterClass method");
	    }

	    @AfterSuite
	    public void afterSuite() {
	        System.out.println("AfterSuite method");
	    }
	    
		
		
	}

