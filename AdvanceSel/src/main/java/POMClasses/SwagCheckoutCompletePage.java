package POMClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SwagCheckoutCompletePage {
	
	public SwagCheckoutCompletePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//h2[text()='Thank you for your order!']")
	private WebElement Thankyou;
	
	@FindBy(xpath="//button[text()='Open Menu']")
	private WebElement OpenMenuButton;
	
	@FindBy(xpath="//a[text()='Logout']")
	private WebElement SLogout;

	public WebElement getThankyou() {
		return Thankyou;
	}

	public WebElement getOpenMenuButton() {
		return OpenMenuButton;
	}

	public WebElement getSLogout() {
		return SLogout;
	}
	
	
}
