package de.hoppmann.dataReadIn;

import java.util.List;

import de.hoppmann.databases.DbConnectionHolder;
import de.hoppmann.databases.dataDB.variants.Annotation;
import de.hoppmann.databases.dataDB.variants.Variant;
import de.hoppmann.databases.dataDB.variants.VariantDB;

public class PrepareOwnMaf {
	
	
	
	
	public PrepareOwnMaf () {
		prepareOwnMaf();
	}
	
	
	
	private void prepareOwnMaf() {
		VariantDB varDB = DbConnectionHolder.getInstance().getVariantsDB();
		int numberOfPatients = varDB.getNumberOfPatientsWithEntries();
		List<Annotation> allAnnos = varDB.getAllAnnotations();
		
		for (Annotation curAnno : allAnnos) {
			List<Variant> varList = varDB.getVariantByAnnotation(curAnno);
			int alleleCount = 0;
			for (Variant curVar : varList) {
				if (curVar.getGtType() == 1)
					alleleCount++;
				else if (curVar.getGtType() == 3)
					alleleCount += 2;
			}
			
			Double ownMaf = (alleleCount) / (numberOfPatients * 2.0);
			curAnno.setOwnMaf(ownMaf);
		}
		varDB.persistAnnotationsAsBatch(allAnnos);
	}

}
