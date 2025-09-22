package practice;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class CreateCampaignWithStatus {
    public static void main(String[] args) throws InterruptedException, IOException {
        FileInputStream fis = new FileInputStream("C:\\Users\\Admin\\Desktop\\commondata.properties.txt");
        Properties prop = new Properties();
        prop.load(fis);
        String browser = prop.getProperty("browser");
        String url = prop.getProperty("url");
        String un = prop.getProperty("un");
        String pw = prop.getProperty("pw");
        WebDriver driver = null;
           if(browser.equalsIgnoreCase("edge"))
               driver=  new EdgeDriver();
           else if (browser.equalsIgnoreCase("chrome"))
               driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get(url);
        driver.findElement(By.id("username")).sendKeys(un);
        driver.findElement(By.id("inputPassword")).sendKeys(pw,Keys.ENTER);
        driver.findElement(By.xpath("//span[contains(text(),'Create Campaign')]/..")).click();
        driver.findElement(By.name("campaignName")).sendKeys("fghi");
        driver.findElement(By.name("campaignStatus")).sendKeys("Active");
        driver.findElement(By.name("targetSize")).sendKeys("5");
        driver.findElement(By.xpath("//button[contains(text(),'Create Campaign')]")).click();
        WebElement toast = driver.findElement(By.xpath("//div[@role='alert']"));
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfAllElements(toast));
        WebElement toastclose = driver.findElement(By.xpath("//button[@aria-label='close']"));
        if(toast.getText().contains("fghi")){
            System.out.println("campaign created");
            toastclose.click();
        }
        else {
            System.out.println("failed");
            toastclose.click();
        }
        WebElement usericon = driver.findElement(By.xpath("//div[@class='user-icon']"));
        Actions actions=new Actions(driver);
        actions.moveToElement(usericon).perform();
        WebElement logoutbtn= driver.findElement(By.xpath("//div[text()='Logout ']"));
        actions.moveToElement(logoutbtn).click(logoutbtn).perform();
        Thread.sleep(3000);
        driver.quit();

    }
}
