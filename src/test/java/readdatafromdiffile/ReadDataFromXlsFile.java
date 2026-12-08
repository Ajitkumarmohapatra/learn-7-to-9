package readdatafromdiffile;

import java.io.File;

import org.testng.annotations.Test;

import jxl.Cell;
import jxl.Sheet;
import jxl.Workbook;

public class ReadDataFromXlsFile {
	
	@Test
	public void test() throws Exception {
		
		String path="D:\\ClasssRoom-Testing\\batch07to09pm\\src\\main\\resources\\data\\data.xls";
		Workbook w= Workbook.getWorkbook(new File(path));
		Sheet s =w.getSheet(0); // Also we can write "sheet1"
		Cell c = s.getCell(0, 0);
		System.out.println(c.getContents());
		int total =s.getRows();
		System.out.println(total);
		int totalColumns=s.getColumns();
		System.out.println(totalColumns);
		
		
		// read complete data 
		int rows=s.getRows();
		int col=s.getColumns();
		for(int i=1;i<rows;i++){
			System.out.println("test case no :"+(i));
			for(int j=0;j<col;j++) {
				System.out.println(s.getCell(j, i).getContents()); //getContents() will read data from particular cell .  
				
			//	System.out.println(i+" "+c);
			}
			
		}
	}
	

}
