package de.hoppmann.testing;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.laboratory.primer.PrimerDB;

public class TestClass {

	
	public TestClass() {
		PrimerDB primDB = DbConnectionHolder.getInstance().getPrimerDB();
		
		System.out.println(primDB.getPrimerAnnotationByGeneName("a"));
	}
	
	
	
	
	
	
	
}
