package readdatafromdiffile;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class Readdatafromxlsxexcelfile {

    @Test
    public void example() throws Exception {

        // Excel file path
        String path = "D:\\ClasssRoom-Testing\\batch07to09pm\\src\\main\\resources\\data\\data.xlsx";

        // Create File object
        File file = new File(path);

        // Read Excel file
        FileInputStream fi = new FileInputStream(file);

        // Create Workbook object
        XSSFWorkbook w = new XSSFWorkbook(fi);

        // Get first sheet
        XSSFSheet s = w.getSheetAt(0);

        // Get number of rows
        int rows = s.getLastRowNum();

        // Loop through rows
        for (int i = 0; i <= rows; i++) {

            System.out.println("Test case no " + i);

            XSSFRow r = s.getRow(i);




            // Get number of cells
            int cells = r.getLastCellNum();

            // Loop through cells
            for (int j = 0; j < cells; j++) {

                XSSFCell c = r.getCell(j);

             
                    System.out.println(c.toString());
        
            }
        }

        // Close workbook and file
        w.close();
        fi.close();
    }
}