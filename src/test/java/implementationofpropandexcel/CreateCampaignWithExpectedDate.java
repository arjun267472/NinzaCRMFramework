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
import pom.NinzaCRMCreateCampaignPage;
import pom.NinzaCRMHomePage;
import pom.NinzaCRMLoginPage;

import java.io.IOException;

public class CreateCampaignWithExpectedDate {
    public static void main(String[] args) throws IOException {
        PropFileUtility plib= new PropFileUtility();
        ExcelFileUtility elib = new ExcelFileUtility();
        WebDriverUtility wdlib= new WebDriverUtility();
        JavaUtility jlib= new JavaUtility();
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
        NinzaCRMLoginPage lp= new NinzaCRMLoginPage(driver);
        lp.getUn().sendKeys(un);
        lp.getPw().sendKeys(pw,Keys.ENTER);
        String name = elib.toReadExcelFile("Sheet1",1,0);
        String size = elib.toReadExcelFile("Sheet1",1,1);
        NinzaCRMHomePage hp= new NinzaCRMHomePage(driver);
        hp.getPluscreatecamapingn().click();
        NinzaCRMCreateCampaignPage ccp = new NinzaCRMCreateCampaignPage(driver);
        ccp.getCampaignname().sendKeys(name);
        String required = jlib.toGetExpectedDate();
        ccp.getExpecteddate().sendKeys(required);
        ccp.getTargetsize().sendKeys(size);
        ccp.getCreatecampaignbutton().click();
        WebElement toast = hp.getToast();
        wdlib.waitForVisibility(driver,toast);
        WebElement toastclose = hp.getToastclose();
        if(toast.getText().contains(name)){
            System.out.println("campaign created");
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
