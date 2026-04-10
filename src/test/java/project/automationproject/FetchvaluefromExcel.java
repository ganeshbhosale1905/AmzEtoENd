package project.automationproject;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.NumberToTextConverter;

public class FetchvaluefromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		//Assignment 117:NumberToTextConverter Class

		FileInputStream fis=new FileInputStream("C:\\Users\\bhosa\\eclipse-workspace\\automationproject\\target\\Excelsheet\\Test Data.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		 String password =NumberToTextConverter.toText(wb.getSheet("Login").getRow(2).getCell(1).getNumericCellValue());
		 
		 System.out.println(password);

	}

}
