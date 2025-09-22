package takingscreenshotsprgm;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;

public class TakingMultipleScreenshots {
    public static void main(String[] args) throws IOException {
        WebDriver driver=new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://www.instagram.com");
        Date date = new Date();
        String newdate= date.toString().replace(" ","_").replace(":","_");
        TakesScreenshot ts=(TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest= new File("./screenshots/ss_"+newdate+".png");
        FileHandler.copy(src,dest);
    }
}
