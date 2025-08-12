package DataFromExcel;

import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ReadDataFromExcel {
	
	public static void main(String[] args) {

		String path = "\\C:\\Users\\dell\\eclipse-workspace\\TestNG-2\\src\\Utlities\\Untitled spreadsheet.xlsx";
		String sheetName = "Sheet1";

		XSSFWorkbook ExcelBook;
		XSSFSheet ExcelSheet;
		XSSFCell Excelcell;
		
		try {
			FileInputStream ExcelFile = new FileInputStream(path);
			ExcelBook = new XSSFWorkbook(ExcelFile);
			ExcelSheet = ExcelBook.getSheet(sheetName);
			Excelcell = ExcelSheet.getRow(1).getCell(1);
			String cellData = Excelcell.getStringCellValue();
			System.out.println(cellData);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}
