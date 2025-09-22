package testng;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class DPFlipkartExcel {
    @DataProvider
    public Object[][] productDetails() throws IOException {
        FileInputStream fis = new FileInputStream("./src/test/resources/E30.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("Sheet5");
        int rowcount = sh.getLastRowNum();
        Object[][] ob = new Object[rowcount][2];
        for (int i=0; i<rowcount;i++){
            ob[i][0]=sh.getRow(i+1).getCell(0).getStringCellValue();
            ob[i][1]=sh.getRow(i+1).getCell(1).getStringCellValue();
        }
        wb.close();
        return ob;
    }

    @Test(dataProvider = "productDetails")
    public void getPrice(String brand, String product) {
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://www.flipkart.com/");
        driver.findElement(By.name("q")).sendKeys(brand, Keys.ENTER);
        List<WebElement> prods = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
        for (WebElement prod : prods) {
            if(prod.getText().contains(product)){
                WebElement price= driver.findElement(RelativeLocator.with(By.xpath("//div[@class='Nx9bqj _4b5DiR']")).toRightOf(prod));
                System.out.println(prod.getText()+"==="+price.getText());
                break;
            }
        }
        driver.quit();
    }
}
