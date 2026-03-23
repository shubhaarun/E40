package Implementation;


import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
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
import org.openqa.selenium.support.ui.WebDriverWait;

import GenericUtility.ExcelUtility;
import GenericUtility.JavaUtility;
import GenericUtility.PropertyUtility;
import GenericUtility.WebDriverUtility;
import POMClasses.CreateCampaignPage;
import POMClasses.HomePage;
import POMClasses.LoginPage;

public class CreateCampaignWithExpectedDate 
{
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
	
		
		String CAMPAIGNNAME = elib.toReadDataFromExcel("campaign",1,0);
		String TARGETSIZE = elib.toReadDataFromExcel("campaign",1,1);
		
				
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
		
		//loginPage POMclasses
		LoginPage lp=new LoginPage(driver);
		lp.getUsername().sendKeys(USERNAME);
		lp.getPassword().sendKeys(PASSWORD);
		lp.getLoginButton().click();
		
		//HomePage POM classes
		HomePage hp=new HomePage(driver);
		hp.getCreatecampaign().click();
		
		//CreateCampaignPage POM classes
		CreateCampaignPage ccp=new CreateCampaignPage(driver);
		ccp.getCampaignName().sendKeys(CAMPAIGNNAME+jlib.randomAlpha());
		WebElement size = ccp.getTargetSize();
		size.clear();
		size.sendKeys(TARGETSIZE);
		
		ccp.getExpectedclosedate().sendKeys(jlib.expectedDate());
		ccp.getCreateCampaignbutton().click();
		
		//validate
		WebElement toastmsg = hp.getToastmsg();
		wlib.expicitwait(driver, toastmsg);
		
		String msg = toastmsg.getText();
		if(msg.contains(CAMPAIGNNAME))
		{
			System.out.println("campaign created");
		}
		else
		{
			System.out.println("not created");
		}
		Thread.sleep(5000);
		
		//logout
		WebElement icon = hp.getUsericon();
		wlib.clickToElement(driver, icon);
		
		hp.getLogout().click();
		
		driver.quit();
		
		
	}
	

}
