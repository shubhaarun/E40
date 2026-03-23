package TestNg;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority {
	
	@Test(priority = 0)
	public void createAccount() {
		Reporter.log("Account is created",true);
	}

	@Test(priority = 1)
public void updateAccount() {
	Reporter.log("Account is updated",true);
	}
	@Test(priority = 2)
public void deleteAccount() {
	Reporter.log("Account is deleted",true);
	
	//-ve value is least value which is executed first
	//default value is 0 next 2nd executed
	//+ve value is 3rd executed
}
}
