package com.qa.utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {
	
	    public static Object[][] getTestData(String sheetName) throws IOException {
	        
	        String path = System.getProperty("user.dir") + "/testData/SaucedemoLoginData.xlsx";
	        FileInputStream fis = new FileInputStream(path);
	        XSSFWorkbook workbook = new XSSFWorkbook(fis);
	        XSSFSheet sheet = workbook.getSheet(sheetName);
	        
	        int rowCount = sheet.getLastRowNum();
	        int colCount = sheet.getRow(0).getLastCellNum();
	        
	        Object[][] data = new Object[rowCount][colCount];
	        
	        for (int i = 0; i < rowCount; i++) {
	            for (int j = 0; j < colCount; j++) {
	                
	                data[i][j] = sheet.getRow(i + 1).getCell(j).toString().trim();
	            }
	        }
	        workbook.close();
	        return data;
	    }
	}


