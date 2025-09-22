package sampleassertionprgm;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import java.time.Duration;

public class SampleHardAssertion {
    @Test
    public void hardassertion1(){
        WebDriver driver=new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        String expected="demo web shop";
        driver.get("https://demowebshop.tricentis.com/");
        String actual=driver.getTitle();
        Assert.assertEquals(expected,actual);
        Reporter.log("hardassert",true);

    }
}
