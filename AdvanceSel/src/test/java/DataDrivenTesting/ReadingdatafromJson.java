package DataDrivenTesting;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class ReadingdatafromJson {
	public static void main(String[] args) throws IOException, ParseException {
		FileReader reader=new FileReader("./src\\test\\resources\\Commondata.json");
		JSONParser Jparse=new JSONParser();
		Object javaobj = Jparse.parse(reader);
		JSONObject obj=(JSONObject)javaobj;
		String BROWSER = obj.get("browser").toString();
		String URL = obj.get("url").toString();
		String USERNAME = obj.get("username").toString();
		String PASSWORD = obj.get("password").toString();
		
		WebDriver driver=null;
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		}else if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
	}

}
