package de.hoppmann.databases.addRetrieveVariantDB;

import java.util.Set;

import de.hoppmann.databases.dataDB.seqManager.PatientInfo;
import de.hoppmann.databases.dataDB.seqManager.RunInfo;

public interface ILoadInformation {

	
	public PatientInfo getPatInfo();
	public RunInfo getRunInfo();
	public Double getMafFilter();
	public String getImpact();
	public String getPatId();
	public Set<String> getGeneSet();
	
	
}
