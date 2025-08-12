package excel;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ReadDataFromExcel {
	
	
	public static void ExcelData(String[] args) {

		XSSFWorkbook ExcelWBook;
		XSSFSheet WsheetName;
		XSSFCell cell;

		String excelPath = "\\Users\\dell\\eclipse-workspace\\RetriveExcelData\\src\\Utilities\\Untitled spreadsheet.xlsx";
		String sheetName = "Sheet1";
		
		try {
			FileInputStream ExcelFile= new FileInputStream(excelPath);
			ExcelWBook=new XSSFWorkbook(ExcelFile);
			WsheetName=ExcelWBook.getSheet(sheetName);
			cell=WsheetName.getRow(0).getCell(2);
			String cellData=cell.getStringCellValue();
			System.out.println("Cell values is: "+cellData);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
}
