package day3;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		String excelFilepath = ".\\Files\\Excelrfruit.xlsx";
		FileInputStream inputstream = new FileInputStream(excelFilepath);
		
		
		
		XSSFWorkbook workbook = new XSSFWorkbook(inputstream);
		XSSFSheet sheet = workbook.getSheetAt(0);

		int rowCount = sheet.getLastRowNum();

		for (int r = 0; r <= rowCount; r++) {
		    XSSFRow row = sheet.getRow(r);
		   

		    int colCount = row.getLastCellNum();  // Get actual columns in this row

		    for (int c = 0; c < colCount; c++) {
		        XSSFCell cell = row.getCell(c);
		        
		        switch (cell.getCellType()) {
		            case STRING : System.out.print(cell.getStringCellValue()); break;
		            case NUMERIC: System.out.print(cell.getNumericCellValue());break;
		            case BOOLEAN: System.out.print(cell.getBooleanCellValue());break;
		            
		    }
		    System.out.println();
		}
	}
	}
}



