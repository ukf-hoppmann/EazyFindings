package de.hoppmann.databases.propertyFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

/**
 * @author Anselm
 * Create a confing file for general settings only needed once and not per user and applicable before hibernate connection
 */
public class ConfigFile {
	
	static private String propFileName = "";
	static private Properties props = new Properties();
	
	static private String lastUsedDatabase = "lastUsedDatabase";
	static private List<String> databaseNameList = Arrays.asList("eazyData", "eazyScience");
	static private String mariaDbServerIp = "mariaDbServerIp";
	
	
	static {
		propFileName = (new File(".")).getAbsolutePath();
		propFileName += File.separator + "config" + File.separator + "config.properties";
		checkForFile(propFileName);
		loadConfig();
	}
	
	
	static private void checkForFile(String propFileName)  {
		try {
			File file = new File(propFileName);
			if (!file.exists()) {
				file.createNewFile();
				loadConfig();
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

	static public List<String> getDatabaseNameList () {
		return databaseNameList;
	}

	static public String getLastUsedDatabase () {
		return lastUsedDatabase;
	}
	
	static public void setLastUsedDatabase (String dbPath) {
		storeConfig(dbPath, lastUsedDatabase);
	}

	public static String getMariaDbServerIp() {
		return mariaDbServerIp;
	}



	
	
	
	

}
