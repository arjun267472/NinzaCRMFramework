package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Random;

public class CreateProduct {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("http://49.249.28.218:8098/");
        Random r=new Random();
        int random = r.nextInt(5000);
        driver.findElement(By.id("username")).sendKeys("rmgyantra");
        driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999", Keys.ENTER);
        driver.findElement(By.linkText("Products")).click();
        driver.findElement(By.xpath("//span[text()='Add Product']")).click();
        driver.findElement(By.name("productName")).sendKeys("fghkl"+random);
        WebElement category = driver.findElement(By.name("productCategory"));
        Select select1 = new Select(category);
        select1.selectByValue("Electronics");
        WebElement quant = driver.findElement(By.name("quantity"));
        quant.clear();
        quant.sendKeys("5");
        WebElement price = driver.findElement(By.name("price"));
        price.clear();
        price.sendKeys("1000");
        WebElement vendor=driver.findElement(By.name("vendorId"));
        Select select2 = new Select(vendor);
        select2.selectByValue("VID_001");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        WebElement toast = driver.findElement(By.xpath("//div[@role='alert']"));
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfAllElements(toast));
        WebElement toastclose = driver.findElement(By.xpath("//button[@aria-label='close']"));
        if(toast.getText().contains("fghij")){
            System.out.println("product created");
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
