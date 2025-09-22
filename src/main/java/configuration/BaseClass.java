package configuration;

import genericUtility.ExcelFileUtility;
import genericUtility.JavaUtility;
import genericUtility.PropFileUtility;
import genericUtility.WebDriverUtility;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.*;
import pom.NinzaCRMCreateCampaignPage;
import pom.NinzaCRMCreateProductPage;
import pom.NinzaCRMHomePage;
import pom.NinzaCRMLoginPage;

import java.io.IOException;

public class BaseClass {
    public WebDriver driver;
    public static WebDriver sdriver;
    public PropFileUtility plib= new PropFileUtility();
    public ExcelFileUtility elib = new ExcelFileUtility();
    public JavaUtility jlib= new JavaUtility();
    public WebDriverUtility wdlib= new WebDriverUtility();
    public NinzaCRMLoginPage lp;
    public NinzaCRMHomePage hp;
    public NinzaCRMCreateCampaignPage ccp;
    public NinzaCRMCreateProductPage cpp;
    @BeforeSuite(groups = {"smoke","integration"})
    public void beforesuite(){
        Reporter.log("db connect",true);
    }
    @AfterSuite(groups = {"smoke","integration"})
    public void aftersuite(){
        Reporter.log("db disconnect",true);
    }
    @BeforeTest(groups = {"smoke","integration"})
    public void beforetest(){
        Reporter.log("parallel exe",true);
    }
    @AfterTest(groups = {"smoke","integration"})
    public void aftertest(){
        Reporter.log("parallel exe done",true);
    }
//    @Parameters("BROWSER")
    @BeforeClass(groups = {"smoke","integration"})
    public void beforeclass() throws IOException {
//        String browser=BROWSER;
        String browser = plib.toReadPropFile("browser");
        if(browser.equalsIgnoreCase("edge")){
            driver=  new EdgeDriver();}
        else if (browser.equalsIgnoreCase("chrome")){
            driver=new ChromeDriver();}
          sdriver=driver;
          lp= new NinzaCRMLoginPage(driver);
          hp= new NinzaCRMHomePage(driver);
          ccp = new NinzaCRMCreateCampaignPage(driver);
          cpp = new NinzaCRMCreateProductPage(driver);
    }

    @AfterClass(groups = {"smoke","integration"})
    public void afterclass(){
        driver.quit();
    }
    @BeforeMethod(groups = {"smoke","integration"})
    public void beforemethod() throws IOException {
        String url = plib.toReadPropFile("url");
        String un = plib.toReadPropFile("un");
        String pw = plib.toReadPropFile("pw");
        driver.manage().window().maximize();
        wdlib.waitImplicitly(driver);
        driver.get(url);
        lp.getUn().sendKeys(un);
        lp.getPw().sendKeys(pw, Keys.ENTER);

    }
    @AfterMethod(groups = {"smoke","integration"})
    public void aftermethod(){
        WebElement usericon = hp.getUsericon();
        wdlib.mouseHover(driver,usericon);
        WebElement logoutbtn= hp.getLogout();
        wdlib.leftClick(driver,logoutbtn);
    }
}
