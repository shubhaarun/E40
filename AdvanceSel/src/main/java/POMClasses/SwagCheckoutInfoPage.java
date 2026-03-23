package POMClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SwagCheckoutInfoPage {
	
	public SwagCheckoutInfoPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="first-name")
	private WebElement firstname;
	
	@FindBy(id="last-name")
	private WebElement Lastname;
	
	@FindBy(id="postal-code")
	private WebElement Postalcode;
	
	@FindBy(id="continue")
	private WebElement ContinueButton;

	public WebElement getFirstname() {
		return firstname;
	}

	public WebElement getLastname() {
		return Lastname;
	}

	public WebElement getPostalcode() {
		return Postalcode;
	}

	public WebElement getContinueButton() {
		return ContinueButton;
	}
	
	

}
