package de.hoppmann.databases;

import org.hibernate.Session;

import de.hoppmann.databases.dataDB.clinicalInformation.ClinicInfoDB;
import de.hoppmann.databases.dataDB.config.ConfigDB;
import de.hoppmann.databases.dataDB.laboratory.primer.PrimerDB;
import de.hoppmann.databases.dataDB.panels.PanelDB;
import de.hoppmann.databases.dataDB.reportSniplets.SnipletsDB;
import de.hoppmann.databases.dataDB.seqManager.SeqManagerDB;
import de.hoppmann.databases.dataDB.variants.VariantDB;
import de.hoppmann.databases.geneInfoDB.GeneInfoDB;

public class DbConnectionHolder extends MariaDbConfigurations {

	private static DbConnectionHolder instance;
	private static PanelDB panelDB;
	private static SnipletsDB snipletsDB;
	private static GeneInfoDB geneInfoDB;
	private static SeqManagerDB seqManagerDB;
	private static ConfigDB configDB;
	private static VariantDB variantsDB;
	private static PrimerDB primerDB;
	private static ClinicInfoDB clinicInfoDB;
	private static Session session = sessionFactory.openSession();
	
	
	
	private DbConnectionHolder(String configurationXmlPath) {}
	
	
	
	
	
	public static synchronized DbConnectionHolder getInstance(String configurationXmlPath) {
		
		if (DbConnectionHolder.instance == null) {
			DbConnectionHolder.instance = new DbConnectionHolder(configurationXmlPath);
		}
		return DbConnectionHolder.instance;
	}
	public static synchronized DbConnectionHolder getInstance() {
		return getInstance(null);
	}



	public void clearSession() {
		session.clear();
	}
	
	public void closeSession () {
		if (session != null) {
			session.close();
		}
	}
	
	public ConfigDB getConfigDB () {
		if (configDB == null)
			configDB = new ConfigDB();
		return configDB;
	}
	

	public PanelDB getPanelDB() {

		if (panelDB == null)
			panelDB = new PanelDB(session);
		return panelDB;
	}


	

	public SnipletsDB getSnipletsDB() {
		
		if (snipletsDB == null)
			snipletsDB = new SnipletsDB();
		return snipletsDB;
	}

	
	public GeneInfoDB getGeneInfoDB() {
		
		if (geneInfoDB == null)
			geneInfoDB = new GeneInfoDB();
		return geneInfoDB;
	}
	
	
	
	public SeqManagerDB getSeqManagerDB() {
		
		if (seqManagerDB == null)
			seqManagerDB = new SeqManagerDB(session);
		return seqManagerDB;
	}
	
	
	public VariantDB getVariantsDB() {
		
		if (variantsDB == null)
			variantsDB = new VariantDB(session);
		return variantsDB;
	}
	
	public PrimerDB getPrimerDB() {
		if (primerDB == null)
			primerDB = new PrimerDB(session);
		return primerDB;
	}

	public ClinicInfoDB getClinicInfoDB() {
		if (clinicInfoDB == null)
			clinicInfoDB = new ClinicInfoDB(session);
		return clinicInfoDB;
	}
	
	
	
	
	
}
