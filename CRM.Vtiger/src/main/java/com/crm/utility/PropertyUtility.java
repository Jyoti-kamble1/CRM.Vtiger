package com.crm.utility;

import java.io.FileInputStream;
//import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;


public class PropertyUtility {
	
	
	public String getDataFromProperties(String key) {
		String data="";
		try(FileInputStream fis=new FileInputStream("./data/common_data.properties")){
			Properties pro = new Properties();
			pro.load(fis);
			data  = pro.getProperty(key);
			
		} 
		catch (IOException e) {
			e.printStackTrace();
		}
		return data;
	}
	
}
