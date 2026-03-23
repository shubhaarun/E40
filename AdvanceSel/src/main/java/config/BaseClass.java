package config;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import GenericUtility.ExcelUtility;
import GenericUtility.JavaUtility;
import GenericUtility.PropertyUtility;
import GenericUtility.WebDriverUtility;
import POMClasses.HomePage;
import POMClasses.LoginPage;

public class BaseClass {
	public PropertyUtility plib=new PropertyUtility();
	public WebDriverUtility wlib=new WebDriverUtility();
	public ExcelUtility elib=new ExcelUtility();
	public JavaUtility jlib=new JavaUtility();
	public WebDriver driver=null;
	public static WebDriver sdriver=null;//listener
	@BeforeSuite(groups = "smoketest")
	public void beforesuite() {
		Reporter.log("database connectivity-->beforesuite",true);
	}

	@AfterSuite(groups = "smoketest")
	public void aftersuite() {
		Reporter.log("closing database connectivity-->aftersuite",true);
	}
	
	@BeforeTest(groups = "smoketest")
	public void beforetest() {
		Reporter.log("used for parallel execution-->beforetest",true);
	}
	
	@AfterTest(groups = "smoketest")
	public void aftertest() {
		Reporter.log("used for parallel execution-->aftertest",true);
	}
	
	//@Parameters("BROWSER")
	@BeforeClass(groups = "smoketest")
	public void beforeclass() throws IOException {
		//String BROWSER=browser;
	//	String BROWSER = System.getProperty("browser");
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>(); 
		prefs.put("profile.password_manager_leak_detection", false); 
		settings.setExperimentalOption("prefs", prefs); 
		String BROWSER = plib.toReadDataFromPropertyFile("browser");
		
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver(settings);
		}else if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}
		sdriver=driver;//after launching the browser non-static 'driver' to static driver 'sdriver'
		wlib.maximize(driver);
		wlib.implicitWait(driver);
		
	}
	@AfterClass(groups = "smoketest")
	public void afterclass() {
		driver.quit();
	}
	@BeforeMethod(groups = "smoketest")
	public void beforemethod() throws IOException {
		String URL = plib.toReadDataFromPropertyFile("url");
		String USERNAME = plib.toReadDataFromPropertyFile("username");
		String PASSWORD = plib.toReadDataFromPropertyFile("password");
        driver.get(URL);
		
		//loginPage POMclasses
		LoginPage lp=new LoginPage(driver);
		lp.getUsername().sendKeys(USERNAME);
		lp.getPassword().sendKeys(PASSWORD);
		lp.getLoginButton().click();
	}
	@AfterMethod(groups = "smoketest")
	public void aftermethod() {
		HomePage hp=new HomePage(driver);
		WebElement icon = hp.getUsericon();
		wlib.clickToElement(driver, icon);
		hp.getLogout().click();
	}

}
