package de.hoppmann.databases;

import de.hoppmann.databases.dataDB.config.ConfigDB;
import de.hoppmann.databases.dataDB.panels.PanelDB;
import de.hoppmann.databases.dataDB.reportSniplets.SnipletsDB;
import de.hoppmann.databases.dataDB.seqManager.SeqManagerDB;
import de.hoppmann.databases.dataDB.variants.VariantsDB;
import de.hoppmann.databases.geneInfoDB.GeneInfoDB;

public class DbConnectionHolder {

	private static DbConnectionHolder instance;
	private static PanelDB panelDB;
	private static SnipletsDB snipletsDB;
	private static GeneInfoDB geneInfoDB;
	private static SeqManagerDB seqManagerDB;
	private static ConfigDB configDB;
	private static VariantsDB variantsDB;
	
	
	private DbConnectionHolder () {}
	
	
	public static synchronized DbConnectionHolder getInstance() {
		if (DbConnectionHolder.instance == null) {
			DbConnectionHolder.instance = new DbConnectionHolder();
		}

		return DbConnectionHolder.instance;
	}

	
	public static ConfigDB getConfigDB () {
		if (configDB == null) {
			configDB = ConfigDB.getInstance();
		}
		return configDB;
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
	
	
	
	public static SeqManagerDB getSeqManagerDB() {
		
		if (seqManagerDB == null) {
			seqManagerDB = new SeqManagerDB();
		}
		return seqManagerDB;
	}
	
	
	public static VariantsDB getVariantsDB() {
		if (variantsDB == null) {
			variantsDB = new VariantsDB();
		}
		
		return variantsDB;
	}
	
	
	
	
	
	
	
	
}
