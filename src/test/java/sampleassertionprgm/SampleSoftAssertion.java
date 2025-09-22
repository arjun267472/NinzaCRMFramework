package sampleassertionprgm;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class SampleSoftAssertion {
    @Test
    public void softassertion1(){
        WebDriver driver=new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        String expected="demo web shop";
        driver.get("https://demowebshop.tricentis.com/");
        String actual=driver.getTitle();
        SoftAssert sa=new SoftAssert();
        sa.assertEquals(expected,actual);
        Reporter.log("softassert",true);
        driver.quit();
        sa.assertAll();
    }
}
