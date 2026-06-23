package com.crm.utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String getDataFromExcel(String shName, int rwidx, int clidx) {
		String data="";
		try(FileInputStream fis = new FileInputStream("./data/test_data"); 
				Workbook wb = WorkbookFactory.create(fis)){
			
			Sheet sh = wb.getSheet(shName);
			Row rw = sh.getRow(rwidx);
			data = rw.getCell(clidx).getStringCellValue();
			
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		return data;
	}
}
