package ddtexcel;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.IOException;

public class ReadingFromExcel {
    public static void main(String[] args) throws IOException {
        FileInputStream fis = new FileInputStream("./src/test/resources/E30.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        String value1 = wb.getSheet("Sheet1").getRow(1).getCell(0).getStringCellValue();
        String value2 = wb.getSheet("Sheet1").getRow(2).getCell(0).getStringCellValue();
        System.out.println(value1+" "+value2);

    }
}
