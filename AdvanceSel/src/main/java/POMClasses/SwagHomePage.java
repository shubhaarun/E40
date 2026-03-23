package POMClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SwagHomePage {
	
	public SwagHomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="(//button[text()='Add to cart'])[1]")
	private WebElement AddtoCart;
	
	@FindBy(xpath="//a[@data-test='shopping-cart-link']")
	private WebElement ShoppinCart;

	public WebElement getAddtoCart() {
		return AddtoCart;
	}

	public WebElement getShoppinCart() {
		return ShoppinCart;
	}

}
