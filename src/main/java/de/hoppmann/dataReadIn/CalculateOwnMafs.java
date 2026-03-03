package de.hoppmann.dataReadIn;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.variants.Annotation;
import de.hoppmann.databases.dataDB.variants.VariantDB;

public class CalculateOwnMafs {
	
	
	
	
	static public Double run(Annotation annotation) {
		VariantDB varDB = DbConnectionHolder.getInstance().getVariantsDB();
		int numberOfPatients = varDB.getNumberOfPatientsWithEntries();

		int alleleCount = 0;
		alleleCount += varDB.getNumOfHetVariantsByAnnotation(annotation);
		alleleCount += varDB.getNumOfHomVariantsByAnnotation(annotation) * 2;
		
		Double ownMaf = alleleCount * 1.0 / numberOfPatients; 
		
		return ownMaf;
		
	}

}
