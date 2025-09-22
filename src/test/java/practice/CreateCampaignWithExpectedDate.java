package practice;
import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

public class CreateCampaignWithExpectedDate {
    public static void main(String[] args)  {
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("http://49.249.28.218:8098/");
        driver.findElement(By.id("username")).sendKeys("rmgyantra");
        driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999",Keys.ENTER);
        driver.findElement(By.xpath("//span[contains(text(),'Create Campaign')]/..")).click();
        driver.findElement(By.name("campaignName")).sendKeys("fghi");
        Date d = new Date();
        SimpleDateFormat sim= new SimpleDateFormat("dd-MM-yyyy");
        sim.format(d);
        Calendar cal=sim.getCalendar();
        cal.add(Calendar.DAY_OF_MONTH,30);
        String required = sim.format(cal.getTime());
        driver.findElement(By.name("expectedCloseDate")).sendKeys(required);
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
        driver.quit();
    }
}
