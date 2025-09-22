package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NinzaCRMCreateCampaignPage {
    public NinzaCRMCreateCampaignPage(WebDriver driver) {
        PageFactory.initElements(driver,this);
    }
    @FindBy(name = "campaignName") private WebElement campaignname;
    @FindBy(name = "campaignStatus") private WebElement campaignstatus;
    @FindBy(name = "targetSize") private WebElement targetsize;
    @FindBy(xpath = "//button[contains(text(),'Create Campaign')]") private WebElement createcampaignbutton;
    @FindBy(name = "expectedCloseDate") private WebElement expecteddate;

    public WebElement getCampaignname() {
        return campaignname;
    }

    public WebElement getCampaignstatus() {
        return campaignstatus;
    }

    public WebElement getTargetsize() {
        return targetsize;
    }

    public WebElement getCreatecampaignbutton() {
        return createcampaignbutton;
    }

    public WebElement getExpecteddate() {
        return expecteddate;
    }
}
