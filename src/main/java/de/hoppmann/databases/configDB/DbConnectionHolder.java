package de.hoppmann.databases.configDB;

import de.hoppmann.databases.configDB.panels.PanelDB;
import de.hoppmann.databases.configDB.reportSnipletsDB.SnipletsDB;

public class DbConnectionHolder {

	private static DbConnectionHolder instance;
	private static PanelDB panelDB;
	private static SnipletsDB snipletsDB;
	
	
	private DbConnectionHolder () {}
	
	
	public static synchronized DbConnectionHolder getInstance() {
		if (DbConnectionHolder.instance == null) {
			DbConnectionHolder.instance = new DbConnectionHolder();
		}

		return DbConnectionHolder.instance;
	}


	public static PanelDB getPanelDB() {

		if (panelDB == null) {
			panelDB = new PanelDB();
		}
		return panelDB;
	}


	

	public static SnipletsDB getSnipletsDB() {
		
		if (snipletsDB == null) {
			snipletsDB = new SnipletsDB();
		}
		return snipletsDB;
	}

	
	
	
	
	
	
	
	
	
}
