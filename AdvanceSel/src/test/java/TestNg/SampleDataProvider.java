package TestNg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SampleDataProvider {
	
	@DataProvider
	public Object[][] logindetails() {
		Object[][] obj=new Object[3][2];
				obj[0][0]="shubha";
		       obj[0][1]="shubha123";
		       
		       obj[1][0]="rama";
		       obj[1][1]="rama123";
		       
		       obj[2][0]="hita";
		       obj[2][1]="hita123";
		       
				return obj;
	}
	@Test(dataProvider = "logindetails")
public void login(String un,String pwd) throws InterruptedException {
	WebDriver driver=new EdgeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("http://49.249.28.218:8098/");
	driver.findElement(By.id("username")).sendKeys(un);
	driver.findElement(By.id("inputPassword")).sendKeys(pwd);
	Thread.sleep(2000);
	driver.close();
}
}
