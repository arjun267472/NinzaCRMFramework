package testng;

import org.testng.Reporter;
import org.testng.annotations.*;

public class configannotSample {
    @Test
    public void test1(){
        Reporter.log("test1",true);
    }
    @Test
    public void test2(){
        Reporter.log("test2",true);
    }
    @BeforeSuite
    public void beforesuite(){
        Reporter.log("db connect",true);
    }
    @AfterSuite
    public void aftersuite(){
        Reporter.log("db disconnect",true);
    }
    @BeforeTest
    public void beforetest(){
        Reporter.log("parallel exe",true);
    }
    @AfterTest
    public void aftertest(){
        Reporter.log("parallel exe done",true);
    }
    @BeforeClass
    public void beforeclass(){
        Reporter.log("launch browser",true);
    }
    @AfterClass
    public void afterclass(){
        Reporter.log("closing browser",true);
    }
    @BeforeMethod
    public void beforemethod(){
        Reporter.log("login to app",true);
    }
    @AfterMethod
    public void aftermethod(){
        Reporter.log("logout from app",true);
    }
}
