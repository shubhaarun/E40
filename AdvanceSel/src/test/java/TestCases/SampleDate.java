package TestCases;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class SampleDate {
	public static void main(String[] args)
	{
	Date d=new Date();
	System.out.println(d);//web feb 17:17:26:ISt 2026
	SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");
	String currentdate = sim.format(d);
	System.out.println(currentdate);//18-02-2026
	//after 15 days
	Calendar cal = sim.getCalendar();
	cal.add(cal.DAY_OF_MONTH,15);
	String expecteddate = sim.format(cal.getTime());
	System.out.println(expecteddate);//05-03-2026
	}

}
