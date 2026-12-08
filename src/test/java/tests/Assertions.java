package tests;

import org.testng.annotations.Test;

import org.testng.Assert;

public class Assertions {
	   @Test
	    public void testAssertions() {
	        // 1. assertEquals()
	        // Compare expected and actual values
	        String actualName = "Ajit";
	        String expectedName = "Ajit";

	        Assert.assertEquals(actualName, expectedName);

	        System.out.println("assertEquals Passed");       
	        // 2. assertNotEquals()     // Compare values are NOT equal
	        int a = 10;
	        int b = 20;
	        Assert.assertNotEquals(a, b);
	        System.out.println("assertNotEquals Passed");
	        // 3. assertTrue()        // Condition should return TRUE
	        int x = 50;
	        int y = 20;
	        Assert.assertTrue(x > y);
	        System.out.println("assertTrue Passed");      
	        // 4. assertFalse()
	        // Condition should return FALSE
	        Assert.assertFalse(x < y);
	        System.out.println("assertFalse Passed");     
	        // 5. assertNull()  // Value should be NULL	       
	        String data = null;
	        Assert.assertNull(data);
	        System.out.println("assertNull Passed");	       
	        // 6. assertNotNull()     // Value should NOT be NULL
	        String city = "Mumbai";
	        Assert.assertNotNull(city);
	        System.out.println("assertNotNull Passed");
	    }

}
