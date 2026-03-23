package TestNg;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Sample2 {
	@Test
	public void aa() {
		Reporter.log("aa executed",true);
		
	}
	@Test
public void AA() {
	Reporter.log("AA executed",true);
	}
	@Test
public void aA() {
	Reporter.log("aA executed",true);
}
	@Test
public void Aa() {
	Reporter.log("Aa executed",true);
}
	@Test
public void bb() {
	Reporter.log("bb executed",true);
}
	@Test
public void BB() {
	Reporter.log("BB executed",true);
}

}
