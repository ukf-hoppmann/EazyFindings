package de.hoppmann.databases.dataDB.clinicalInformation;

import org.hibernate.Session;

import de.hoppmann.databases.MariaDbConfigurations;

public class ClinicInfoDB extends MariaDbConfigurations {

	private Session session;
	
	public ClinicInfoDB (Session session) {
		this.session = session;
	}
	
	
	
	
	
}
