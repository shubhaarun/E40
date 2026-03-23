package POMClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	
	public ProductPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath ="//span[text()='Add Product']")
	private WebElement AddProductbutton;

	@FindBy(name ="productName")
	private WebElement ProductName;
	
	@FindBy(name ="productCategory")
	private WebElement ProductCategory;
	
	@FindBy(name ="quantity")
	private WebElement Quantity;
	
	@FindBy(name ="price")
	private WebElement Price;
	
	@FindBy(name ="vendorId")
	private WebElement VendorId;
	
	@FindBy(xpath ="//button[text()='Add']")
	private WebElement Addbutton;

	public WebElement getAddProductbutton() {
		return AddProductbutton;
	}

	public WebElement getProductName() {
		return ProductName;
	}

	public WebElement getProductCategory() {
		return ProductCategory;
	}

	public WebElement getQuantity() {
		return Quantity;
	}

	public WebElement getPrice() {
		return Price;
	}

	public WebElement getVendorId() {
		return VendorId;
	}

	public WebElement getAddbutton() {
		return Addbutton;
	}

}
