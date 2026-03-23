package TestNg;


import org.testng.Reporter;
import org.testng.annotations.Test;

public class Sample1 {
	
	@Test(priority = -2)
	public void zepto() {
		Reporter.log("hello zepto",true);
	}
	@Test(priority = 0)
public void blinkit() {
	Reporter.log("hello blinkit",true);
	}
	@Test(priority = -1)
public void swiggy() {
	Reporter.log("hello swiggy",true);
}
	@Test(priority = 1)
public void instamart() {
	Reporter.log("hello instamart",true);
}
	@Test(priority = 2)
public void zomato() {
	Reporter.log("hello zomato",true);
}//-ve value is least value which is executed first
	//default value is 0 next 2nd executed
	//+ve value is 3rd executed
}
