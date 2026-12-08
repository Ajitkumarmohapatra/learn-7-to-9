package readdatafromdiffile;



import java.io.File;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

import jxl.Workbook;

public class ReadDataFromXlsxFile {

    @Test
    public void example() throws Exception {

        String path = "D:\\ClasssRoom-Testing\\batch07to09pm\\src\\main\\resources\\data\\data.xlsx";

//        File file = new File(path);
//        FileInputStream fi = new FileInputStream(file);
     //   Workbook w= Workbook.getWorkbook(new File(path));
        XSSFWorkbook w = new XSSFWorkbook(path);
        XSSFSheet s = w.getSheetAt(0);
        DataFormatter f =new DataFormatter(); // read different types of in excel (like  number, string)

        int rows = s.getLastRowNum();

        for (int i = 0; i <= rows; i++) {

            System.out.println("test case no " + i);

            XSSFRow r = s.getRow(i);

            int cells = r.getLastCellNum();

            for (int j = 0; j < cells; j++) {

                XSSFCell c = r.getCell(j);
             //   System.out.println(c.getRichStringCellValue());
                System.out.println(f.formatCellValue(c));
            }
        }

        w.close();
    //    fi.close();
    }
}
