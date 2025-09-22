package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NinzaCRMHomePage {
    public NinzaCRMHomePage(WebDriver driver) {
        PageFactory.initElements(driver,this);
    }
    @FindBy(linkText = "Campaigns") private WebElement campaignslink;
    @FindBy(linkText = "Products") private WebElement productslink;
    @FindBy(xpath = "//div[@class='user-icon']") private WebElement usericon;
    @FindBy(xpath = "//div[@class='dropdown-item logout']") private  WebElement logout;
    @FindBy(xpath = "//span[text()='Create Campaign']") private WebElement pluscreatecamapingn;
    @FindBy(xpath = "//div[@role='alert']") private WebElement toast;
    @FindBy(xpath = "//button[@aria-label='close']") private WebElement toastclose;

    public WebElement getCampaignslink() {
        return campaignslink;
    }

    public WebElement getProductslink() {
        return productslink;
    }

    public WebElement getUsericon() {
        return usericon;
    }

    public WebElement getLogout() {
        return logout;
    }

    public WebElement getPluscreatecamapingn() {
        return pluscreatecamapingn;
    }

    public WebElement getToast() {
        return toast;
    }

    public WebElement getToastclose() {
        return toastclose;
    }
}
