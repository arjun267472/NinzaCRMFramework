package genericUtility;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelFileUtility {
    public String toReadExcelFile(String sheetname, int rownum, int cellnum) throws IOException {
        FileInputStream fil = new FileInputStream("./src/test/resources/E30.xlsx");
        Workbook wb = WorkbookFactory.create(fil);
        String data=wb.getSheet(sheetname).getRow(rownum).getCell(cellnum).getStringCellValue();
        wb.close();
        return data;
    }
    public int toGetLastRowNumOfExcel(String sheetname) throws IOException {
        FileInputStream fil = new FileInputStream("./src/test/resources/E30.xlsx");
        Workbook wb = WorkbookFactory.create(fil);
        int rowcount = wb.getSheet(sheetname).getLastRowNum();
        wb.close();
        return rowcount;
    }
}
