package product;

import configuration.BaseClass;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import java.io.IOException;

@Listeners(listenerutility.ListenerImplementation.class)
public class ProductTest extends BaseClass {
    @Test(groups = {"smoke","integration"})
    public void createProductTest() throws IOException {
        int random=jlib.toGetRandomNum();
        hp.getProductslink().click();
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
        String msg= toast.getText();
        toastclose.click();
        Assert.assertEquals(msg,"Product "+name+random+" Successfully Added");
    }

}
