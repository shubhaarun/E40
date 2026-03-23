package Product;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import POMClasses.HomePage;
import POMClasses.ProductPage;
import config.BaseClass;

@Listeners(Listener.ListenerImplementation.class)
public class CreateProductTest extends BaseClass {

	@Test
	public void createProductWithMandatoryFieldTest() throws EncryptedDocumentException, IOException {
		
		String PRODUCTNAME = elib.toReadDataFromExcel("product",1,0);
		String CATEGORY = elib.toReadDataFromExcel("product",1,1);
		String QUANTITY = elib.toReadDataFromExcel("product",1,2);
		String PRICE = elib.toReadDataFromExcel("product",1,3);
		String VENDOR = elib.toReadDataFromExcel("product",1,4);
		
		//HomePage POM classes
				HomePage hp=new HomePage(driver);
				hp.getProduct().click();
				
				//ProductPage POMclasses
				ProductPage pp=new ProductPage(driver);
				String productname = PRODUCTNAME+jlib.randomNumber();
				pp.getAddProductbutton().click();
				pp.getProductName().sendKeys(productname);
				WebElement category = pp.getProductCategory();
				wlib.selectByVisisbleText(category, CATEGORY);
				WebElement quantity = pp.getQuantity();
				quantity.clear();
				quantity.sendKeys(QUANTITY);
				WebElement price = pp.getPrice();
				price.clear();
				price.sendKeys(PRICE);
				WebElement vendor = pp.getVendorId();
				wlib.selectByVisisbleText(vendor, VENDOR);
				pp.getAddbutton().click();
				
				//validate
						WebElement toastmsg = hp.getToastmsg();
						wlib.expicitwait(driver, toastmsg);
						
						String msg = toastmsg.getText();
						Assert.assertEquals(msg,"Product "+productname+" Successfully Added");
		
	}
}
