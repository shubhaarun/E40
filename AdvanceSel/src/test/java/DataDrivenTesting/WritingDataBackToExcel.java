package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WritingDataBackToExcel {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		//To write single data back to excel
		/*FileInputStream fis=new FileInputStream("./src\\test\\resources\\E40.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		Row r = sh.getRow(1);
		Cell cell = r.createCell(2);
		cell.setCellValue("pass");
		FileOutputStream fos=new FileOutputStream("./src\\test\\resources\\E40.xlsx");
		wb.write(fos);
		wb.close();*/
		
		//to write multiple data back to excel sheet
		FileInputStream fis=new FileInputStream("./src\\test\\resources\\E40.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet2");
		Row r = sh.getRow(0);
		if(r==null) {
			r=sh.createRow(0);
		}
		r.createCell(0).setCellValue("Name");
		r.createCell(1).setCellValue("Job");
		r.createCell(2).setCellValue("Salary");
		
		Row r1=sh.getRow(1);
		if(r1==null) {
			r1=sh.createRow(1);
		}
		r1.createCell(0).setCellValue("Sita");
		r1.createCell(1).setCellValue("TestEngineer");
		r1.createCell(2).setCellValue("20000");
		
		
		FileOutputStream fos=new FileOutputStream("./src\\test\\resources\\E40.xlsx");
		wb.write(fos);
		wb.close();
		
		
		
		
	}

}
