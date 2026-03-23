package POMClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath ="//span[text()='Create Campaign']")
	private WebElement Createcampaign;
	
	@FindBy(linkText ="Products")
	private WebElement Product;
	
	@FindBy(xpath ="//div[@class='user-icon']")
	private WebElement Usericon;
	
	
	@FindBy(xpath="//div[text()='Logout ']")
			private WebElement Logout;
	
	@FindBy(xpath ="//div[@role='alert']")
	private WebElement Toastmsg;

	public WebElement getCreatecampaign() {
		return Createcampaign;
	}

	public WebElement getProduct() {
		return Product;
	}

	public WebElement getUsericon() {
		return Usericon;
	}

	public WebElement getLogout() {
		return Logout;
	}

	public WebElement getToastmsg() {
		return Toastmsg;
	}
	
			
	

}
