package com.jsexecutor.utility;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.jsexecutor.models.RegistrationInfo;

import java.io.FileInputStream;

import java.io.IOException;


/**
 * Utility class for Excel operations using Apache POI
 */
public class ExcelUtil {

    /**
     * Read test data from Excel file
     * 
     * @param filePath  Path to Excel file
     * @param sheetName Sheet name
     * @return List of test data maps
     * @throws IOException 
     */
    public static RegistrationInfo readExcelData(String filePath, String sheetName) {
    	
    	String[] excelData = null;
    	RegistrationInfo data = null;
    	
    	System.out.println("Reading data from Excel file.");
    	System.out.println("");
		try {
			FileInputStream file=new FileInputStream(filePath);
			XSSFWorkbook workBook = new XSSFWorkbook(file);
	        XSSFSheet sheet = workBook.getSheet(sheetName);
	        XSSFRow row = sheet.getRow(0);
	        int cellCount= row.getLastCellNum();
	        excelData = new String[cellCount];
	        DataFormatter formatter = new DataFormatter();
	        
	        
	        for(int i=0;i<cellCount;i++) {
	        	XSSFCell cell = row.getCell(i);
	        	excelData[i]= (cell!=null)?formatter.formatCellValue(cell) : "";
	        }
	        workBook.close();
	        System.out.println("Workbook closed");
	        System.out.println("");
	        file.close();
	        System.out.println("file closed");
	        System.out.println("");
	        
	        data= new RegistrationInfo(excelData[0],excelData[1],excelData[2],excelData[3],excelData[4],excelData[5]);


	        
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
    	return data;
       
    }

    /**
     * Get cell value as string regardless of cell type
     * 
     * @param cell Excel cell
     * @return Cell value as string
     */
}
