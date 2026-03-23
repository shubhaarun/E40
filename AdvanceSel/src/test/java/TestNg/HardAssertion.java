package TestNg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertion {
	@Test
	public void sample() throws InterruptedException {
	
	String expTitle="ninza";
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://49.249.28.218:8098/");
		String actualTitle=driver.getTitle();
		Assert.assertEquals(expTitle, actualTitle);
		//System.out.println("hello"); any line of code after hard assertion fails wont execute
		

}
}