package testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

//priority,invocation count,threadpoolsize
public class Program2 {
    @Test(priority = 0)
    public void createAccount(){
        Reporter.log("created",true);
    }
    @Test(priority = 1,invocationCount = 5,threadPoolSize = 2)
    public void updateAccount(){
        Reporter.log("updated",true);
        WebDriver driver =new EdgeDriver();
        driver.manage().window().maximize();
    }
    @Test(priority = 2,enabled = false)
    public void deleteAccount(){
       Reporter.log("deleted",true);
    }
}
