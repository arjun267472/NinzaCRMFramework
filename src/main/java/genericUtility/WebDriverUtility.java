package genericUtility;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.Set;

public class WebDriverUtility {
    public void toCloseBrowser(WebDriver driver){
        driver.quit();
    }
    public String[] toGetDetailsOfPage(WebDriver driver){
        String[] strarray= {driver.getCurrentUrl(),driver.getTitle(), driver.getPageSource()};
        return strarray;
    }
    public void openInNewTab(WebDriver driver,WebElement element){
        Actions actions = new Actions(driver);
        actions.contextClick(element).keyDown(Keys.ARROW_DOWN).keyUp(Keys.ARROW_DOWN).
                keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
    }
    public void switchToChildWindow(WebDriver driver,String childname){
        String parent = driver.getWindowHandle();
        Set<String> child = driver.getWindowHandles();
        child.remove(parent);
        for (String s : child) {
            driver.switchTo().window(s);
            if(driver.getTitle().contains(childname)){
                break;
            }
        }
    }
    public void switchBackToParent(WebDriver driver){
        String parent = driver.getWindowHandle();
        driver.switchTo().window(parent);
    }
    public void selectFromDropDown(WebElement element,String visibletext){
        Select select=new Select(element);
        select.selectByVisibleText(visibletext);
    }
    public void select1FromDropDown(WebElement element,String value){
        Select select=new Select(element);
        select.selectByValue(value);
    }
    public void selectFromDropDown(WebElement element,int index){
        Select select=new Select(element);
        select.selectByIndex(index);
    }
    public void waitImplicitly(WebDriver driver){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }
    public void waitForVisibility(WebDriver driver,WebElement element){
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOf(element));
    }
    public void switchToFrame(WebDriver driver,int index){
        driver.switchTo().frame(index);
    }
    public void switchToFrame(WebDriver driver,String idorname){
        driver.switchTo().frame(idorname);
    }
    public void switchToFrame(WebDriver driver,WebElement frameelement){
        driver.switchTo().frame(frameelement);
    }
    public void mouseHover(WebDriver driver,WebElement element){
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }
    public void leftClick(WebDriver driver,WebElement element){
        Actions actions = new Actions(driver);
        actions.click(element).perform();
    }
    public void rightClick(WebDriver driver,WebElement element){
        Actions actions = new Actions(driver);
        actions.contextClick(element).perform();
    }
    public void doubleClick(WebDriver driver,WebElement element){
        Actions actions = new Actions(driver);
        actions.doubleClick(element).perform();
    }
    public void switchToAlertAndAccept(WebDriver driver){
        driver.switchTo().alert().accept();
    }
    public void switchToAlertAndDismiss(WebDriver driver){
        driver.switchTo().alert().dismiss();
    }
    public void switchToAlertAndSendKeys(WebDriver driver,String key){
        driver.switchTo().alert().sendKeys(key);
    }
    public void switchToAlertAndGetText(WebDriver driver){
        driver.switchTo().alert().getText();
    }
}
