package tests;

import org.testng.annotations.Test;

public class enablecheck {
	
	@Test(enabled=false)
	public void randomTest() {
		System.out.println("This is under to the randomTest() , this method will not run .");
	}
	@Test(enabled = true)
	public void structureTest() {
		System.out.println("This is under to structureTest()  this method will run .");
	}

}
