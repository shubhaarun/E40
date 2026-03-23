package GenericUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	
	public void maximize(WebDriver driver) {
		driver.manage().window().maximize();
	}
	public void implicitWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	public void expicitwait(WebDriver driver,WebElement ele) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(ele));
		
	}
	public void selectByindex(WebElement ele,int index) {
		Select sel=new Select(ele);
		sel.selectByIndex(index);
	}
	
	public void selectByValue(WebElement ele,String value) {
		Select sel=new Select(ele);
		sel.selectByValue(value);
	}
	public void selectByVisisbleText(WebElement ele,String text) {
		Select sel=new Select(ele);
		sel.selectByVisibleText(text);
	}
	
	public void moveToElement(WebDriver driver,WebElement ele) {
		Actions act=new Actions(driver);
		act.moveToElement(ele).perform();
		}
	public void clickToElement(WebDriver driver,WebElement ele) {
		Actions act=new Actions(driver);
		act.moveToElement(ele).click().perform();
		}
	public void rightClick(WebDriver driver,WebElement ele) {
		Actions act=new Actions(driver);
		act.contextClick(ele).perform();
		}
	public void doubleClick(WebDriver driver,WebElement ele) {
		Actions act=new Actions(driver);
		act.doubleClick(ele).perform();
		}
	public void switchToAlertAndok(WebDriver driver) {
		driver.switchTo().alert().accept();
	}	
	public void switchToAlertAndCancel(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	public String switchToAlertAndGetText(WebDriver driver) {
		String text=driver.switchTo().alert().getText();
		return text;
	}
	public void switchToAlertAndSendKeys(WebDriver driver,String text) {
		driver.switchTo().alert().sendKeys(text);
	}
	public void switchToFrame(WebDriver driver,int index) {
		driver.switchTo().frame(index);
	}
	public void switchToFrame(WebDriver driver,String IdorName) {
		driver.switchTo().frame(IdorName);
	}
	public void switchToFrame(WebDriver driver,WebElement ref) {
		driver.switchTo().frame(ref);
	}
	
	
}

