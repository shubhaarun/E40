package TestNg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Sample3 {

	@Test
	public void sample() throws InterruptedException {
	
	String expTitle="ninza";
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://49.249.28.218:8098/");
		String actualTitle=driver.getTitle();
		System.out.println(actualTitle);
		if(expTitle.equals(actualTitle)) {
			System.out.println("pass");
		}else
		{
			System.out.println("fail");
		}
}
}
