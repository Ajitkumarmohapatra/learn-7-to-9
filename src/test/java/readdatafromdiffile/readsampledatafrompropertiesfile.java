package readdatafromdiffile;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

import org.testng.annotations.Test;

public class readsampledatafrompropertiesfile {
	
	@Test
	public void readData() throws  Exception {
		String path="D:\\ClasssRoom-Testing\\batch07to09pm\\src\\main\\resources\\config\\global.properties";
		//path of the properties file .
		Properties prop=new Properties(); // to read key and value pair data

		
		File file=new File(path); // to represent the current file 
		FileInputStream fi=new FileInputStream(file); // opens file for reading 
		prop.load(fi); // load properties into properties object 
		System.out.println(prop.getProperty("env")); // give the value of env
		
		for (Object key : prop.keySet()) {
		   System.out.println(key + " = " + prop.getProperty(key.toString()));
		}
		
		
	}

}









