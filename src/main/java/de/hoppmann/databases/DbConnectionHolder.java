package de.hoppmann.databases;

import de.hoppmann.databases.configDB.panels.PanelDB;
import de.hoppmann.databases.configDB.reportSnipletsDB.SnipletsDB;
import de.hoppmann.databases.geneInfoDB.GeneInfoDB;

public class DbConnectionHolder {

	private static DbConnectionHolder instance;
	private static PanelDB panelDB;
	private static SnipletsDB snipletsDB;
	private static GeneInfoDB geneInfoDB;
	
	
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

	
	public static GeneInfoDB getGeneInfoDB() {
		
		if (geneInfoDB == null) {
			geneInfoDB = new GeneInfoDB();
		}
		return geneInfoDB;
	}
	
	
	
	
	
	
	
	
	
}
