package implementationofpropandexcel;

import genericUtility.ExcelFileUtility;
import genericUtility.JavaUtility;
import genericUtility.PropFileUtility;
import genericUtility.WebDriverUtility;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import pom.NinzaCRMCreateProductPage;
import pom.NinzaCRMHomePage;
import pom.NinzaCRMLoginPage;

import java.io.IOException;

public class CreateProduct {
    public static void main(String[] args) throws IOException {
        PropFileUtility plib= new PropFileUtility();
        ExcelFileUtility elib = new ExcelFileUtility();
        WebDriverUtility wdlib= new WebDriverUtility();
        JavaUtility jlib=new JavaUtility();
        String browser = plib.toReadPropFile("browser");
        String url = plib.toReadPropFile("url");
        String un = plib.toReadPropFile("un");
        String pw = plib.toReadPropFile("pw");
        WebDriver driver = null;
        if(browser.equalsIgnoreCase("edge"))
            driver=  new EdgeDriver();
        else if (browser.equalsIgnoreCase("chrome"))
            driver=new ChromeDriver();
        driver.manage().window().maximize();
        wdlib.waitImplicitly(driver);
        driver.get(url);
        int random=jlib.toGetRandomNum();
        NinzaCRMLoginPage lp= new NinzaCRMLoginPage(driver);
        lp.getUn().sendKeys(un);
        lp.getPw().sendKeys(pw,Keys.ENTER);
        NinzaCRMHomePage hp=new NinzaCRMHomePage(driver);
        hp.getProductslink().click();
        NinzaCRMCreateProductPage cpp = new NinzaCRMCreateProductPage(driver);
        cpp.getPlusaddproduct().click();
        String name = elib.toReadExcelFile("Sheet3",1,0);
        String cat = elib.toReadExcelFile("Sheet3",1,1);
        String quantity = elib.toReadExcelFile("Sheet3",1,2);
        String pr = elib.toReadExcelFile("Sheet3",1,3);
        String ven = elib.toReadExcelFile("Sheet3",1,4);
        cpp.getProductname().sendKeys(name+random);
        WebElement category = cpp.getProductcategory();
        wdlib.select1FromDropDown(category,cat);
        WebElement quant = cpp.getQuantity();
        quant.clear();
        quant.sendKeys(quantity);
        WebElement price = cpp.getPrice();
        price.clear();
        price.sendKeys(pr);
        WebElement vendor=cpp.getVendorid();
        wdlib.selectFromDropDown(vendor,ven);
        cpp.getCreateproductbutton().click();
        WebElement toast = hp.getToast();
        wdlib.waitForVisibility(driver,toast);
        WebElement toastclose = hp.getToastclose();
        if(toast.getText().contains(name+random)){
            System.out.println("product created");
            toastclose.click();
        }
        else {
            System.out.println("failed");
            toastclose.click();
        }
        WebElement usericon = hp.getUsericon();
        wdlib.mouseHover(driver,usericon);
        WebElement logoutbtn= hp.getLogout();
        wdlib.leftClick(driver,logoutbtn);
        driver.quit();

    }
}
