package samplepomtest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;

public class SEETestWithoutPOM {
    public static void main(String[] args) {
        WebDriver driver =new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://www.instagram.com");
        WebElement un= driver.findElement(By.name("username"));
        WebElement pw = driver.findElement(By.name("password"));
        un.sendKeys("asdf");
        pw.sendKeys("1234");
        driver.navigate().refresh();
        un.sendKeys("asdf");
        pw.sendKeys("1234");

    }
}
