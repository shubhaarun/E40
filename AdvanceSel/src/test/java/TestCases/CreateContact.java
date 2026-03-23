package TestCases;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateContact {
	public static void main(String[] args) throws InterruptedException {
		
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
		
		//create campaign
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys("samcamp");
		WebElement size = driver.findElement(By.name("targetSize"));
		size.clear();
		size.sendKeys("10");
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		
		//validate
		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastmsg));
		
		String msg = toastmsg.getText();
		if(msg.contains("samcamp"))
		{
			System.out.println("campaign created");
		}
		else
		{
			System.out.println("not created");
		}
		Thread.sleep(5000);
		driver.findElement(By.xpath("//a[text()='Contacts']")).click();
		driver.findElement(By.xpath("//span[text()='Create Contact']")).click();
		driver.findElement(By.name("organizationName")).sendKeys("taan");
		driver.findElement(By.name("title")).sendKeys("tsme");
		driver.findElement(By.name("contactName")).sendKeys("uuser");
		driver.findElement(By.name("mobile")).sendKeys("4345214789");
		driver.findElement(By.xpath("//button[@style='white-space: nowrap; margin: 5px 10px 16px 0px; padding: 8px; background-color: green; font-size: 12px; display: flex; align-items: center; justify-content: center;']")).click();
		
		String parentid = driver.getWindowHandle();
		Set<String> allid = driver.getWindowHandles();
		allid.remove(parentid);
		for (String str : allid)
		{
		 driver.switchTo().window(str);	
		 Thread.sleep(2000);
		 
		 driver.findElement(By.xpath("//button[text()='Select']")).click();
		 driver.switchTo().window(parentid);
		 driver.findElement(By.xpath("//button[text()='Create Contact']")).click();
	}

	}}
