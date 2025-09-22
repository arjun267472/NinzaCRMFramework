package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NinzaCRMCreateProductPage {
    public NinzaCRMCreateProductPage(WebDriver driver) {
        PageFactory.initElements(driver,this);
    }
    @FindBy(xpath = "//span[text()='Add Product']") private WebElement plusaddproduct;
    @FindBy(name="productName") private WebElement productname;
    @FindBy(name = "productCategory") private WebElement productcategory;
    @FindBy(name = "quantity")private WebElement quantity;
    @FindBy(name = "price")private WebElement price;
    @FindBy(name = "vendorId")private WebElement vendorid;
    @FindBy(xpath = "//button[@type='submit']")private WebElement createproductbutton;

    public WebElement getPlusaddproduct() {
        return plusaddproduct;
    }

    public WebElement getProductname() {
        return productname;
    }

    public WebElement getProductcategory() {
        return productcategory;
    }

    public WebElement getQuantity() {
        return quantity;
    }

    public WebElement getPrice() {
        return price;
    }

    public WebElement getVendorid() {
        return vendorid;
    }

    public WebElement getCreateproductbutton() {
        return createproductbutton;
    }
}
