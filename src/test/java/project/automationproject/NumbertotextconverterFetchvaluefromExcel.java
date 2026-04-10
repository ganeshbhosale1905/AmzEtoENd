package project.automationproject;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class NumbertotextconverterFetchvaluefromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		//Assignment 117:Data Driven Testing
		//When do u get		a) NullPointerException		b) FileNotFoundException		c) IllegalStateException

		FileInputStream fis=new FileInputStream("C:\\Users\\bhosa\\eclipse-workspace\\automationproject\\target\\Excelsheet\\Test Data.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		 Sheet s1=wb.getSheet("Login");
		 Row r1=s1.getRow(2);
		 Cell c1=r1.getCell(1);
		 
		 String value=c1.getStringCellValue();
		 System.out.println(value);

	}

}
