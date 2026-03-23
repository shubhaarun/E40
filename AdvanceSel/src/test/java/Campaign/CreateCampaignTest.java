package Campaign;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import POMClasses.CreateCampaignPage;
import POMClasses.HomePage;
import config.BaseClass;

@Listeners(Listener.ListenerImplementation.class)
public class CreateCampaignTest extends BaseClass {
	@Test(groups = "smoketest")
	public void createCampaignWithMandatoryFieldTest() throws EncryptedDocumentException, IOException {
		
		String CAMPAIGNNAME = elib.toReadDataFromExcel("campaign",1,0);
		String TARGETSIZE = elib.toReadDataFromExcel("campaign",1,1);
		
		//HomePage POM classes
				HomePage hp=new HomePage(driver);
				hp.getCreatecampaign().click();
				
				//CreateCampaignPage POMclasses
				CreateCampaignPage ccp=new CreateCampaignPage(driver);
				String campaignname = CAMPAIGNNAME + jlib.randomAlpha();
				
				ccp.getCampaignName().sendKeys(campaignname);
				WebElement size = ccp.getTargetSize();
				size.clear();
				size.sendKeys(TARGETSIZE);
				ccp.getCreateCampaignbutton().click();
				
				//validate
				WebElement toastmsg = hp.getToastmsg();
				wlib.expicitwait(driver, toastmsg);
				
				String msg = toastmsg.getText();
				System.out.println(msg);
				Assert.assertEquals(msg,"Campaign "+campaignname+" Successfully Added");
			
				
		
		
	}
	@Test(groups = "smoketest")
	public void createCampaignWithStatusTest() throws EncryptedDocumentException, IOException {
		
		String CAMPAIGNNAME = elib.toReadDataFromExcel("campaign",1,0);
		String TARGETSIZE = elib.toReadDataFromExcel("campaign",1,1);
		String STATUS = elib.toReadDataFromExcel("campaign",1,2);
		
		//HomePage POM classes
				HomePage hp=new HomePage(driver);
				hp.getCreatecampaign().click();
						
				//CreateCampaignPage POMclasses
				CreateCampaignPage ccp=new CreateCampaignPage(driver);
				String campaignname = CAMPAIGNNAME + jlib.randomAlpha();
						
				ccp.getCampaignName().sendKeys(campaignname);
				WebElement size = ccp.getTargetSize();
				size.clear();
				size.sendKeys(TARGETSIZE);
				ccp.getCampaignStatus().sendKeys(STATUS);
				ccp.getCreateCampaignbutton().click();
				
				//validate
				WebElement toastmsg = hp.getToastmsg();
				wlib.expicitwait(driver, toastmsg);
				
				String msg = toastmsg.getText();
				Assert.assertEquals(msg,"Campaign "+campaignname+" Successfully Added");
				
				
		
	}
    @Test
	public void createCampaignWithExpectedDateTest() throws EncryptedDocumentException, IOException {
    	String CAMPAIGNNAME = elib.toReadDataFromExcel("campaign",1,0);
		String TARGETSIZE = elib.toReadDataFromExcel("campaign",1,1);
		
		//HomePage POM classes
				HomePage hp=new HomePage(driver);
				hp.getCreatecampaign().click();
				
				//CreateCampaignPage POM classes
				CreateCampaignPage ccp=new CreateCampaignPage(driver);
				String campaignname = CAMPAIGNNAME + jlib.randomAlpha();
				ccp.getCampaignName().sendKeys(campaignname);
				WebElement size = ccp.getTargetSize();
				size.clear();
				size.sendKeys(TARGETSIZE);
				
				ccp.getExpectedclosedate().sendKeys(jlib.expectedDate());
				ccp.getCreateCampaignbutton().click();
				
				//validate
				WebElement toastmsg = hp.getToastmsg();
				wlib.expicitwait(driver, toastmsg);
				
				String msg = toastmsg.getText();
				Assert.assertEquals(msg,"Campaign "+campaignname+" Successfully Added");
				
	}
}
