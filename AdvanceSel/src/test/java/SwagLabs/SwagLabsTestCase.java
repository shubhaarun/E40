package SwagLabs;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.logging.FileHandler;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

import POMClasses.SwagCheckoutCompletePage;
import POMClasses.SwagCheckoutInfoPage;
import POMClasses.SwagCheckoutOverviewPage;
import POMClasses.SwagHomePage;
import POMClasses.SwagLoginPage;
import POMClasses.SwagYourCartPage;

public class SwagLabsTestCase {
	public static void main(String[] args) throws IOException {
		
		FileInputStream fis=new FileInputStream("./src\\test\\resources\\common.properties");
		Properties prop=new Properties();
		prop.load(fis);
		String BROWSER = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		String USERNAME = prop.getProperty("username");
		String PASSWORD = prop.getProperty("password");
		

		FileInputStream fis1=new FileInputStream("./src\\test\\resources\\Swag.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh = wb.getSheet("Sheet1");
		String FIRSTNAME = sh.getRow(1).getCell(0).getStringCellValue();
		String LASTNAME = sh.getRow(1).getCell(1).getStringCellValue();
		String ZIPCODE = sh.getRow(1).getCell(2).getStringCellValue();
		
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
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		
		//SwagLopinpage
		SwagLoginPage slp=new SwagLoginPage(driver);
		slp.getUsername().sendKeys(USERNAME);
		slp.getPassword().sendKeys(PASSWORD);
		slp.getLoginButton().click();
		
		//SwagHomepage
		SwagHomePage shp=new SwagHomePage(driver);
		
		shp.getAddtoCart().click();
		shp.getShoppinCart().click();
		
		//SwagYourcartpage
		SwagYourCartPage syc=new SwagYourCartPage(driver);
		
		syc.getCheckout().click();
		
		//SwagCheckoutInfopage
		SwagCheckoutInfoPage scinfo= new SwagCheckoutInfoPage(driver);
		scinfo.getFirstname().sendKeys(FIRSTNAME);
		scinfo.getLastname().sendKeys(LASTNAME);
		scinfo.getPostalcode().sendKeys(ZIPCODE);
		scinfo.getContinueButton().click();
		
		//swagcheckoutOverviewpage
		SwagCheckoutOverviewPage scoview= new SwagCheckoutOverviewPage(driver);
		scoview.getFinishButton().click();
		
		//swagCheckoutCompletePage
		SwagCheckoutCompletePage scomp= new SwagCheckoutCompletePage(driver);
		
		WebElement ref = scomp.getThankyou();
		File src=ref.getScreenshotAs(OutputType.FILE);
		File dest=new File("./ScreenShots/swag.png");
		org.openqa.selenium.io.FileHandler.copy(src, dest);
		
		scomp.getOpenMenuButton().click();
		scomp.getSLogout().click();
		
		
		
	}

}
