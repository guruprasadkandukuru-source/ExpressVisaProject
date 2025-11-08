package com.crm.expressvisa.GenericLibrary;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
 
	 public String readDatafromProperty(String key) throws IOException {
		 FileInputStream fis = new FileInputStream(iPathConstants.propertypath);
		 Properties p = new Properties();
		 p.load(fis);
		 String DATA = p.getProperty(key);
		 return DATA;
	 }
}
