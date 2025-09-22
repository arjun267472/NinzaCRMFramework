package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InstaLoginPage {
    public InstaLoginPage(WebDriver driver) {
        PageFactory.initElements(driver,this);
    }
    @FindBy(name = "username") private WebElement un;
    @FindBy(name = "password") private WebElement pw;

    public WebElement getUn() {
        return un;
    }

    public WebElement getPw() {
        return pw;
    }
}
