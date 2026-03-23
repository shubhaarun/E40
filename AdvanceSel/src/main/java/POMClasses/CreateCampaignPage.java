package POMClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignPage {
	
	public CreateCampaignPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name ="campaignName")
	private WebElement CampaignName;
	
	@FindBy(name ="campaignStatus")
	private WebElement CampaignStatus;
	
	@FindBy(name ="targetSize")
	private WebElement TargetSize;
	
	@FindBy(name ="expectedCloseDate")
	private WebElement Expectedclosedate;
	
	@FindBy(xpath ="//button[text()='Create Campaign']")
	private WebElement CreateCampaignbutton;

	public WebElement getCampaignName() {
		return CampaignName;
	}

	public WebElement getCampaignStatus() {
		return CampaignStatus;
	}

	public WebElement getTargetSize() {
		return TargetSize;
	}

	public WebElement getExpectedclosedate() {
		return Expectedclosedate;
	}

	public WebElement getCreateCampaignbutton() {
		return CreateCampaignbutton;
	}
	

}
