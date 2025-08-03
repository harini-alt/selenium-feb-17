package day4;

import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteExcel {

	public static void main(String[] args) throws IOException  {
		// TODO Auto-generated method stub
		
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("ExcelR");
		
		Object empdata[][] =  {{"empid","Name"},
		                          {101 ,"Vishwa"},
		                          {102,"Hari"}
		
		};

		int rows = empdata.length;
        int cols = empdata[0].length;

        System.out.println("Rows: " + rows);
        System.out.println("Cols: " + cols);

        for (int r = 0; r < rows; r++) {
            XSSFRow row = sheet.createRow(r);
            for (int c = 0; c < cols; c++) {
                XSSFCell cell = row.createCell(c);
                Object value = empdata[r][c];
        		
        		if(value instanceof String)
        			cell.setCellValue((String)value);
        		if(value instanceof Integer)
        			cell.setCellValue((Integer)value);
        		if(value instanceof Boolean)
        			cell.setCellValue((Boolean)value);
        		
        		
        	}
        }
        String filepath = ".\\Files\\Thursday.xlsx" ;
        FileOutputStream outputStream = new FileOutputStream(filepath);
        workbook.write(outputStream);
        outputStream.close();
        workbook.close();

        System.out.println("Students file written successfully!");
    }

        
        
        
        
        
        		
        		
        		
        		
        	}



        

	


