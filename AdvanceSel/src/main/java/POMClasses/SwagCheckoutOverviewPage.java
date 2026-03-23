package POMClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SwagCheckoutOverviewPage {

	public SwagCheckoutOverviewPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="finish")
	private WebElement FinishButton;

	public WebElement getFinishButton() {
		return FinishButton;
	}
}
