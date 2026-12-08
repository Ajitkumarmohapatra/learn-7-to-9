package advancedexcel_test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class Demo {
	
	@Test
	public void readData() throws Exception {
		String path="D:\\ClasssRoom-Testing\\batch07to09pm\\src\\main\\resources\\advanceexcel\\demo.xlsx";
		File ff= new File(path);
		FileInputStream  fi= new FileInputStream(ff);
	XSSFWorkbook  w= new XSSFWorkbook(fi);
	XSSFSheet s= w.getSheetAt(0);
	int rows = s.getLastRowNum();
	for(int i=0; i <=rows;i++) {
		System.out.println("test case no"+i);
		XSSFRow r=s.getRow(i);
		int cells= r.getLastCellNum();
		for(int j=0;j<cells;j++) {
			XSSFCell c=r.getCell(j);
			 System.out.println(c.getRichStringCellValue());
		}
	}
	 w.close();
     fi.close();
	}

}
