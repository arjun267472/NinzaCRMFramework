package campaign;

import configuration.BaseClass;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import java.io.IOException;

@Listeners(listenerutility.ListenerImplementation.class)
public class CampaignTest extends BaseClass {

    @Test
    public void createCampaignTest() throws IOException,NullPointerException {
      String name = elib.toReadExcelFile("Sheet1",1,0);
      String size = elib.toReadExcelFile("Sheet1",1,1);
      hp.getPluscreatecamapingn().click();
      ccp.getCampaignname().sendKeys(name);
      ccp.getTargetsize().sendKeys(size);
      ccp.getCreatecampaignbutton().click();
      WebElement toast = hp.getToast();
      wdlib.waitForVisibility(driver,toast);
      WebElement toastclose = hp.getToastclose();
      String msg= toast.getText();
      toastclose.click();
      Assert.assertEquals(msg,"Campaign "+name+" Successfully Added");
  }
  @Test(groups = {"smoke","integration"})
  public void createCampaignWithStatusTest() throws IOException {
      String name = elib.toReadExcelFile("Sheet1",1,0);
      String size = elib.toReadExcelFile("Sheet1",1,1);
      String status = elib.toReadExcelFile("Sheet1",1,2);
      hp.getPluscreatecamapingn().click();
      ccp.getCampaignname().sendKeys(name);
      ccp.getCampaignstatus().sendKeys(status);
      ccp.getTargetsize().sendKeys(size);
      ccp.getCreatecampaignbutton().click();
      WebElement toast = hp.getToast();
      wdlib.waitForVisibility(driver,toast);
      WebElement toastclose = hp.getToastclose();
      String msg= toast.getText();
      toastclose.click();
      Assert.assertEquals(msg,"Campaign "+name+" Successfully Added");
  }
  @Test(groups = {"smoke"})
    public void createCampaignWithExpectedDateTest() throws IOException {
      String name = elib.toReadExcelFile("Sheet1",1,0);
      String size = elib.toReadExcelFile("Sheet1",1,1);
      hp.getPluscreatecamapingn().click();
      ccp.getCampaignname().sendKeys(name);
      String required = jlib.toGetExpectedDate();
      ccp.getExpecteddate().sendKeys(required);
      ccp.getTargetsize().sendKeys(size);
      ccp.getCreatecampaignbutton().click();
      WebElement toast = hp.getToast();
      wdlib.waitForVisibility(driver,toast);
      WebElement toastclose = hp.getToastclose();
      String msg= toast.getText();
      toastclose.click();
      Assert.assertEquals(msg,"Campaign "+name+" Successfully Added");
  }

}
