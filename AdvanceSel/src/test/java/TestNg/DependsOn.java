package TestNg;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOn {

	@Test()
	public void createAccount() {
		Reporter.log("Account is created",true);
	}

	@Test(dependsOnMethods = "createAccount")
public void updateAccount() {
	Reporter.log("Account is updated",true);
	}
	@Test(dependsOnMethods = {"createAccount","updateAccount"})
public void deleteAccount() {
	Reporter.log("Account is deleted",true);
	}
}
