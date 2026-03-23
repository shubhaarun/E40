package TestCases;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class FlipCartDataProvider {

	@DataProvider
	public Object[][] flipcart() throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src\\test\\resources\\E40.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet4");
		int rowcount = sh.getLastRowNum();
		Object[][] obj=new Object[rowcount][2];  
		for(int i=0;i<rowcount;i++) {
			obj[i][0]=sh.getRow(i+1).getCell(0).getStringCellValue();
			obj[i][1]=sh.getRow(i+1).getCell(1).getStringCellValue(); 
		}
				return obj;
	}
	@Test(dataProvider = "flipcart")
	public void login(String brand,String version) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/");
		
		WebElement icon = driver.findElement(By.xpath("//span[@role='button']"));
		if(icon.isDisplayed()) {
			icon.click();
		}
		
		driver.findElement(By.xpath("(//input[@title='Search for Products, Brands and More'])[1]")).sendKeys(brand);
		driver.findElement(By.xpath("(//button[@aria-label='Search for Products, Brands and More'])[1]")).click();
		String price = driver.findElement(By.xpath("//div[text()='"+version+"']/../../div[2]/div[1]/div/div[1]")).getText();
		System.out.println(price);
		driver.close();
	}

	
}
