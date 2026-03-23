package TestNg;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled {

	@Test(enabled = true)
	public void shubha() {
		Reporter.log("Hi Shubha",true);
	}
	@Test(enabled = false)
	public void advith() {
		Reporter.log("Hi Advith",true);
	}
	@Test(enabled = true)
	public void samu() {
		Reporter.log("Hi Samu",true);
	}
	@Test(enabled = false)
	public void arun() {
		Reporter.log("Hi Arun",true);
	}
}
