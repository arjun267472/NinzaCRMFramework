package samplepomtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import pom.InstaLoginPage;

import java.time.Duration;

public class SEETestWithPOM {
    public static void main(String[] args) {
        WebDriver driver=new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://www.instagram.com");
        InstaLoginPage ilp= new InstaLoginPage(driver);
        WebElement un= ilp.getUn();
        WebElement pw= ilp.getPw();
        un.sendKeys("asdf");
        pw.sendKeys("1234");
        driver.navigate().refresh();
        un.sendKeys("asdf");
        pw.sendKeys("1234");

    }
}
