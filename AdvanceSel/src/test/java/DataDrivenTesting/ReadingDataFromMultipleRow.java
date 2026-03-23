package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadingDataFromMultipleRow {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src\\test\\resources\\E40.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		int rownum = sh.getLastRowNum();
		//System.out.println(rownum);//to get the row count
		for(int i=0;i<rownum;i++) {
			String name = sh.getRow(i+1).getCell(0).getStringCellValue();
			String name1 = sh.getRow(i+1).getCell(1).getStringCellValue();
			System.out.println(name+"====="+name1);
		
		}
		
	}

}
