package GenericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	public String CurrentDate() {
		Date date=new Date();
		SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");
		String currentDate=sim.format(date);
		return currentDate;
		
	}
	public String expectedDate() {
		Date d=new Date();
		SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");
		String currentDate=sim.format(d);
		//after 15
		Calendar cal=sim.getCalendar();
		cal.add(cal.DAY_OF_MONTH,15);
		String expecteddate = sim.format(cal.getTime());
		return expecteddate;
		
	}
	public int randomNumber() {
		Random rand=new Random();
		int num = rand.nextInt(1000);
		return num;
	}
	public String randomAlpha() {
		Random rand=new Random();
		char Upper=(char)('A'+ rand.nextInt(26));
		String RandomAlphabet = "" + Upper;
		return RandomAlphabet;
	}

}
