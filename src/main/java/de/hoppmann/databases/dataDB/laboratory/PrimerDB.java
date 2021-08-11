package de.hoppmann.databases.dataDB.laboratory;

import org.hibernate.Session;

import de.hoppmann.databases.dataDB.MariaDbConfigurations;

/**
 * @author hoppmann
 *
 *This class handles all operations related to database querys
 *for the primer database table
 */

public class PrimerDB extends MariaDbConfigurations {

	private Session session;
	
	public PrimerDB(Session session) {
		super();
		this.session = session;
	}
	
	
}
