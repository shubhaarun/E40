package TestNg;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

public class TakeScreenShotNinza {
	@Test
	public void sample() throws InterruptedException, IOException 
	{
		Date d=new Date();
		System.out.println(d);
		String newdate = d.toString().replace(" ", "_").replace(":", "_");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest= new File("./ScreenShots/ninza_"+newdate+".png");
		FileHandler.copy(src, dest);
		Thread.sleep(2000);
		driver.quit();

}}
