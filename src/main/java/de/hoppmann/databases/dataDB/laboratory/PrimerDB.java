package de.hoppmann.databases.dataDB.laboratory;

import java.util.List;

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
	
	
	
	
	
	
	public void persist (PrimerGene primerGene, PrimerAnnotation primerAnnotation) {
		session.beginTransaction();
		session.saveOrUpdate(primerGene);
		session.saveOrUpdate(primerAnnotation);
		session.getTransaction().commit();
		
	}

	
	public PrimerAnnotation getPrimerAnnotationByPrimerGene (PrimerGene gene) {
		return null;
	}
	
	
	public PrimerAnnotation getPrimerAnnotationByGeneName (String geneName) {
		return null;
	}
	
	
	public List<String> getGeneList () {
		return null;
	}
	
	
}
