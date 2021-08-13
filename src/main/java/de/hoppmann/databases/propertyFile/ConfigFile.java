package de.hoppmann.databases.propertyFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.time.LocalDate;
import java.util.Properties;

/**
 * @author Anselm
 * Create a confing file for general settings only needed once and not per user
 */
public class ConfigFile {
	
	static private String propFileName = "databases/config.properties";
	static private Properties props = new Properties();
	
	static private String lastPrimerCheckString = "lastCheckedPrimer";
	
	
	
	static {
		checkForFile();
		loadConfig();
	}
	
	
	static private void checkForFile()  {
		try {
			File file = new File(propFileName);
			if (!file.exists()) {
				file.createNewFile();
				loadConfig();
				setLastPrimerCheck(LocalDate.now().minusYears(1000));
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		
			
	}
	
	
	
	static private void loadConfig() {
		try {
			props.load(new FileInputStream(propFileName));
		} catch (IOException e) {
			
			e.printStackTrace();
		}
	}

	
	static public void storeConfig(Object o, String key) {
		
		try (OutputStream output = new FileOutputStream(propFileName)){
			props.setProperty(key, o.toString());
			props.store(output, null);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}


	static public LocalDate getLastPrimerCheck() {
		return LocalDate.parse(props.getProperty(lastPrimerCheckString));
	}

	static public void setLastPrimerCheck(LocalDate lastPrimerCheck) {
		storeConfig(lastPrimerCheck, lastPrimerCheckString);
	}
	
	
	
	
	

}
