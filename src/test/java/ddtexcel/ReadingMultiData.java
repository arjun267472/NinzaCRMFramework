package ddtexcel;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.IOException;

public class ReadingMultiData {
    public static void main(String[] args) throws IOException {
        FileInputStream fis = new FileInputStream("./src/test/resources/E30.xlsx");
        Workbook wb= WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("Sheet2");
        int rowcount = sh.getLastRowNum();
        for (int i = 1; i <=rowcount ; i++) {
            String prodcat = sh.getRow(i).getCell(0).getStringCellValue();
            String prodname = sh.getRow(i).getCell(1).getStringCellValue();
            System.out.println(prodcat+"--"+prodname);
        }
        wb.close();
    }
}
