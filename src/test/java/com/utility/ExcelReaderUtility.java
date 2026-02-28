package com.utility;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.ui.pojo.User;

public class ExcelReaderUtility {
	public static Iterator<User> readExcelFile(String fileName) {

		File xlsxfile = new File(System.getProperty("user.dir") + "//testData//"+ fileName);

		// Read the file
		XSSFWorkbook xssfworkbook = null;
		List<User> userList = null;
		Row row;
		Cell emailAddressCell;
		Cell passwordCell;
		User user;
		XSSFSheet xssfsheet;
		try {
			xssfworkbook = new XSSFWorkbook(xlsxfile);
			userList = new ArrayList<User>();

			// open sheet
			xssfsheet = xssfworkbook.getSheet("LoginTestData");

			Iterator<Row> rowIterator = xssfsheet.iterator();
			rowIterator.next();// skipping first header column name
			while (rowIterator.hasNext()) {
				row = rowIterator.next();
				emailAddressCell = row.getCell(0);
				passwordCell = row.getCell(1);
				user = new User(emailAddressCell.toString(), passwordCell.toString());
				userList.add(user);
				xssfworkbook.close();
			}

		} catch (InvalidFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
		return userList.iterator();
	}
	

}
