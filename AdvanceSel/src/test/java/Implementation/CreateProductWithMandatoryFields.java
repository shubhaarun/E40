package Implementation;


import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import GenericUtility.ExcelUtility;
import GenericUtility.JavaUtility;
import GenericUtility.PropertyUtility;
import GenericUtility.WebDriverUtility;
import POMClasses.HomePage;
import POMClasses.LoginPage;
import POMClasses.ProductPage;

public class CreateProductWithMandatoryFields {
	public static void main(String[] args) throws InterruptedException, IOException
	{
		PropertyUtility plib=new PropertyUtility();
		WebDriverUtility wlib=new WebDriverUtility();
		ExcelUtility elib=new ExcelUtility();
		JavaUtility jlib=new JavaUtility();
		
		String BROWSER = plib.toReadDataFromPropertyFile("browser");
		String URL = plib.toReadDataFromPropertyFile("url");
		String USERNAME = plib.toReadDataFromPropertyFile("username");
		String PASSWORD = plib.toReadDataFromPropertyFile("password");
		
		
		String PRODUCTNAME = elib.toReadDataFromExcel("product",1,0);
		String CATEGORY = elib.toReadDataFromExcel("product",1,1);
		String QUANTITY = elib.toReadDataFromExcel("product",1,2);
		String PRICE = elib.toReadDataFromExcel("product",1,3);
		String VENDOR = elib.toReadDataFromExcel("product",1,4);
		
		
		WebDriver driver=null;
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>(); 
		prefs.put("profile.password_manager_leak_detection", false); 
		settings.setExperimentalOption("prefs", prefs); 
		//WebDriver driver=new ChromeDriver(settings);
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver(settings);
		}else if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}
		
		wlib.maximize(driver);
		wlib.implicitWait(driver);
		driver.get(URL);
		
		//LoginPage POMclasses
		LoginPage lp=new LoginPage(driver);
		lp.getUsername().sendKeys(USERNAME);
		lp.getPassword().sendKeys(PASSWORD);
		lp.getLoginButton().click();
		
		//HomePage POM classes
		HomePage hp=new HomePage(driver);
		hp.getProduct().click();
		
		//ProductPage POMclasses
		ProductPage pp=new ProductPage(driver);
		
		pp.getAddProductbutton().click();
		pp.getProductName().sendKeys(PRODUCTNAME+jlib.randomNumber());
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
				if(msg.contains(PRODUCTNAME))
				{
					System.out.println("product created");
				}
				else
				{
					System.out.println("product not created");
				}
				Thread.sleep(5000);
				
				//logout
				WebElement icon = hp.getUsericon();
				wlib.clickToElement(driver, icon);
				
				hp.getLogout().click();
				
				driver.quit();			
		

	}

}
