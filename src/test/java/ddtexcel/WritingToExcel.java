package ddtexcel;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class WritingToExcel {
    public static void main(String[] args) throws IOException {
        FileInputStream fis = new FileInputStream("./src/test/resources/E30.xlsx");
        Workbook wb= WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("Sheet2");
        sh.getRow(1).createCell(2).setCellValue("pass");
        FileOutputStream fos = new FileOutputStream("./src/test/resources/E30.xlsx");
        wb.write(fos);
        wb.close();
    }
}
