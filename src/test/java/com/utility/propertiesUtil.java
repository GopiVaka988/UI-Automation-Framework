package com.utility;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import com.constants.Env;

public class propertiesUtil {
	public static String readProperty(Env env, String propertyName) {
		System.out.println(System.getProperty("user.dir"));
		// this will point the ,location of the file
		File propFile = new File(System.getProperty("user.dir") + "\\config\\" + env + ".properties");
		// REad the data from file
		FileReader fileReader = null;
		Properties properties = new Properties();
		try {
			fileReader = new FileReader(propFile);
			properties.load(fileReader);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String value = properties.getProperty(propertyName);
		return value;
		//System.out.println(value);

	}

}
