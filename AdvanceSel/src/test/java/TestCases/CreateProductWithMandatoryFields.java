package TestCases;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateProductWithMandatoryFields {
	public static void main(String[] args) throws InterruptedException
	{
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>(); 
		prefs.put("profile.password_manager_leak_detection", false); 
		settings.setExperimentalOption("prefs", prefs); 
		WebDriver driver=new ChromeDriver(settings);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		
		//create product
		driver.findElement(By.xpath("//a[text()='Products']")).click();
		driver.findElement(By.xpath("//span[text()='Add Product']")).click();
		driver.findElement(By.name("productName")).sendKeys("laptops1");
		WebElement product = driver.findElement(By.name("productCategory"));
		Select s1=new Select(product);
		s1.selectByVisibleText("Electronics");
		WebElement quantity = driver.findElement(By.name("quantity"));
		quantity.clear();
		quantity.sendKeys("5");
		WebElement price = driver.findElement(By.name("price"));
		price.clear();
		price.sendKeys("60500");
		WebElement vendor = driver.findElement(By.name("vendorId"));
		Select s2=new Select(vendor);
		s2.selectByVisibleText("Vendor_78713 - (Electronics)");
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		
		//validate
				WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
				WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
				wait.until(ExpectedConditions.visibilityOf(toastmsg));
				
				String msg = toastmsg.getText();
				if(msg.contains("laptops1"))
				{
					System.out.println("product created");
				}
				else
				{
					System.out.println("not created");
				}
				Thread.sleep(5000);
				
				//logout
				WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
				Actions act=new Actions(driver);
				act.moveToElement(icon).perform();
				
				driver.findElement(By.xpath("//div[@class='dropdown-item logout']")).click();
				
				driver.quit();
				
		

	}

}
